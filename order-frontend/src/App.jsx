import React from 'react'
import OrderForm from './OrderForm'
import OrderDashboard from './OrderDashboard'

function App() {
  return (
    <div className="app-container">
      <h1>Order Management System</h1>
      <OrderForm />
      <OrderDashboard />
    </div>
  )
}

export default App
