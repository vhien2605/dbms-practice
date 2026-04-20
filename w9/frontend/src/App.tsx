import { useEffect, useMemo, useState, type ReactNode } from 'react'
import axios from 'axios'
import { BarChart3, MessageSquareText, Package, Users } from 'lucide-react'
import { Bar, BarChart, CartesianGrid, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts'

type RevenuePoint = { year: number; month: number; revenue: number }
type TopProduct = { productCode: string; productName: string; quantitySold: number; revenue: number }
type PivotRow = { productLine: string; officeCode: string; officeCity: string; revenue: number }
type CustomerSummary = { customerNumber: number; customerName: string; country: string; creditLimit: number }
type OrderSummary = { orderNumber: number; orderDate: string; status: string; customerName: string; orderTotal: number }

type ApiResponse<T> = { success: boolean; message: string; data: T }

const api = axios.create({ baseURL: '/api' })

function App() {
  const [revenue, setRevenue] = useState<RevenuePoint[]>([])
  const [topProducts, setTopProducts] = useState<TopProduct[]>([])
  const [pivot, setPivot] = useState<PivotRow[]>([])
  const [customers, setCustomers] = useState<CustomerSummary[]>([])
  const [orders, setOrders] = useState<OrderSummary[]>([])
  const [question, setQuestion] = useState('')
  const [answer, setAnswer] = useState('Hãy hỏi: "Khách hàng nào nợ nhiều nhất?"')

  useEffect(() => {
    const load = async () => {
      const [revenueRes, topRes, pivotRes, customerRes, orderRes] = await Promise.all([
        api.get<ApiResponse<RevenuePoint[]>>('/dashboard/revenue-by-month'),
        api.get<ApiResponse<TopProduct[]>>('/dashboard/top-products'),
        api.get<ApiResponse<PivotRow[]>>('/dashboard/pivot'),
        api.post<ApiResponse<CustomerSummary[]>>('/customers/search', { keyword: '', country: '' }),
        api.post<ApiResponse<OrderSummary[]>>('/orders/search', {}),
      ])
      setRevenue(revenueRes.data.data ?? [])
      setTopProducts(topRes.data.data ?? [])
      setPivot(pivotRes.data.data ?? [])
      setCustomers(customerRes.data.data ?? [])
      setOrders(orderRes.data.data ?? [])
    }
    load().catch(() => {
      setAnswer('Chưa kết nối được backend. Hãy chạy Spring Boot ở cổng 8080.')
    })
  }, [])

  const kpi = useMemo(() => {
    const totalRevenue = revenue.reduce((sum, item) => sum + (item.revenue ?? 0), 0)
    return {
      totalRevenue,
      activeCustomers: customers.length,
      totalOrders: orders.length,
      skus: topProducts.length,
    }
  }, [customers.length, orders.length, revenue, topProducts.length])

  const askBot = async () => {
    if (!question.trim()) return
    const res = await api.post<ApiResponse<{ answer: string }>>('/chat', { question })
    setAnswer(res.data.data.answer)
  }

  return (
    <div className='min-h-screen bg-slate-50'>
      <div className='mx-auto max-w-7xl p-6'>
        <h1 className='mb-6 text-2xl font-bold text-slate-900'>ClassicModels Dashboard</h1>

        <div className='mb-6 grid grid-cols-1 gap-4 md:grid-cols-4'>
          <KpiCard title='Total Revenue' value={kpi.totalRevenue.toLocaleString()} icon={<BarChart3 className='h-5 w-5' />} />
          <KpiCard title='Customers' value={String(kpi.activeCustomers)} icon={<Users className='h-5 w-5' />} />
          <KpiCard title='Orders' value={String(kpi.totalOrders)} icon={<Package className='h-5 w-5' />} />
          <KpiCard title='Top SKUs' value={String(kpi.skus)} icon={<Package className='h-5 w-5' />} />
        </div>

        <div className='grid grid-cols-1 gap-4 lg:grid-cols-3'>
          <div className='rounded-xl bg-white p-4 shadow-sm lg:col-span-2'>
            <h2 className='mb-3 text-lg font-semibold'>Revenue by Month</h2>
            <div className='h-80'>
              <ResponsiveContainer width='100%' height='100%'>
                <BarChart data={revenue}>
                  <CartesianGrid strokeDasharray='3 3' />
                  <XAxis dataKey={(v: RevenuePoint) => `${v.month}/${v.year}`} />
                  <YAxis />
                  <Tooltip />
                  <Bar dataKey='revenue' fill='#2563eb' radius={6} />
                </BarChart>
              </ResponsiveContainer>
            </div>
          </div>

          <div className='rounded-xl bg-white p-4 shadow-sm'>
            <h2 className='mb-3 text-lg font-semibold'>AI Chatbot</h2>
            <div className='mb-3 min-h-24 rounded-md bg-slate-100 p-3 text-sm text-slate-700'>{answer}</div>
            <div className='flex gap-2'>
              <input
                className='w-full rounded-md border border-slate-300 px-3 py-2 text-sm'
                value={question}
                onChange={(event) => setQuestion(event.target.value)}
                placeholder='Hỏi về công nợ hoặc doanh số...'
              />
              <button className='rounded-md bg-blue-600 px-3 py-2 text-white' onClick={askBot}>
                <MessageSquareText className='h-4 w-4' />
              </button>
            </div>
          </div>
        </div>

        <div className='mt-4 grid grid-cols-1 gap-4 lg:grid-cols-2'>
          <SimpleTable
            title='Top Products'
            headers={['Code', 'Product', 'Qty', 'Revenue']}
            rows={topProducts.map((item) => [item.productCode, item.productName, String(item.quantitySold), item.revenue.toLocaleString()])}
          />
          <SimpleTable
            title='Pivot: Product Line vs Office'
            headers={['Product Line', 'Office', 'City', 'Revenue']}
            rows={pivot.map((item) => [item.productLine, item.officeCode, item.officeCity, item.revenue.toLocaleString()])}
          />
        </div>
      </div>
    </div>
  )
}

function KpiCard({ title, value, icon }: { title: string; value: string; icon: ReactNode }) {
  return (
    <div className='rounded-xl bg-white p-4 shadow-sm'>
      <div className='mb-2 flex items-center justify-between text-slate-600'>
        <span className='text-sm'>{title}</span>
        {icon}
      </div>
      <p className='text-xl font-bold text-slate-900'>{value}</p>
    </div>
  )
}

function SimpleTable({ title, headers, rows }: { title: string; headers: string[]; rows: string[][] }) {
  return (
    <div className='rounded-xl bg-white p-4 shadow-sm'>
      <h2 className='mb-3 text-lg font-semibold'>{title}</h2>
      <div className='max-h-80 overflow-auto'>
        <table className='w-full text-left text-sm'>
          <thead className='sticky top-0 bg-slate-100 text-slate-700'>
            <tr>
              {headers.map((header) => (
                <th key={header} className='px-3 py-2'>{header}</th>
              ))}
            </tr>
          </thead>
          <tbody>
            {rows.map((row, index) => (
              <tr key={index} className='border-b border-slate-100'>
                {row.map((cell, cellIndex) => (
                  <td key={cellIndex} className='px-3 py-2'>{cell}</td>
                ))}
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}

export default App
