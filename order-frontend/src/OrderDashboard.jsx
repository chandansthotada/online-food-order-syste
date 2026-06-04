import React, { useEffect, useState } from 'react';
import axios from 'axios';

const OrderDashboard = () => {
  const [orders, setOrders] = useState([]);

  const fetchOrders = async () => {
    try {
      const response = await axios.get('/api/orders');
      if (response.data && response.data.success) {
        setOrders(response.data.data.reverse()); // Show latest first
      }
    } catch (error) {
      console.error('Failed to fetch orders', error);
    }
  };

  useEffect(() => {
    fetchOrders(); // Initial fetch
    const interval = setInterval(() => {
      fetchOrders();
    }, 2000); // Poll every 2 seconds

    return () => clearInterval(interval);
  }, []);

  return (
    <div className="card">
      <h2>Order Dashboard (Live)</h2>
      <div className="dashboard-grid">
        {orders.length === 0 ? <p>No orders found.</p> : null}
        {orders.map((order) => (
          <div key={order.id} className="order-card">
            <h3>Order #{order.id}</h3>
            <p><strong>Customer:</strong> {order.customerId}</p>
            <p><strong>Product:</strong> {order.productCode}</p>
            <p><strong>Quantity:</strong> {order.quantity}</p>
            <p><strong>Price:</strong> ${order.price}</p>
            <div className={`status-badge status-${order.status}`}>
              {order.status}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default OrderDashboard;
