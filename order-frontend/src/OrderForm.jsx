import React, { useState } from 'react';
import axios from 'axios';

const OrderForm = () => {
  const [formData, setFormData] = useState({
    customerId: '',
    productCode: '',
    quantity: 1,
    price: ''
  });
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setMessage('');
    try {
      await axios.post('/api/orders', formData);
      setMessage('Order placed successfully!');
      setFormData({ customerId: '', productCode: '', quantity: 1, price: '' });
    } catch (error) {
      setMessage('Failed to place order.');
    }
    setLoading(false);
  };

  return (
    <div className="card">
      <h2>Create New Order</h2>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Customer ID</label>
          <input type="text" name="customerId" value={formData.customerId} onChange={handleChange} required />
        </div>
        <div className="form-group">
          <label>Product Code</label>
          <input type="text" name="productCode" value={formData.productCode} onChange={handleChange} required />
        </div>
        <div className="form-group">
          <label>Quantity</label>
          <input type="number" name="quantity" min="1" value={formData.quantity} onChange={handleChange} required />
        </div>
        <div className="form-group">
          <label>Price</label>
          <input type="number" step="0.01" name="price" value={formData.price} onChange={handleChange} required />
        </div>
        <button type="submit" disabled={loading}>
          {loading ? 'Processing...' : 'Place Order'}
        </button>
      </form>
      {message && <p style={{ marginTop: '15px', color: '#bb86fc' }}>{message}</p>}
    </div>
  );
};

export default OrderForm;
