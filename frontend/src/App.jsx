import React, { useState, useEffect } from 'react';
import { Container, Typography, Box, Paper, Grid, Button, TextField } from '@mui/material';
import axios from 'axios';

// Configure axios base URL to point to the Gateway
const api = axios.create({
  baseURL: 'http://localhost:8080'
});

function App() {
  const [products, setProducts] = useState([]);
  const [newProduct, setNewProduct] = useState({ name: '', description: '', price: '' });

  const fetchProducts = async () => {
    try {
      const response = await api.get('/products');
      setProducts(response.data);
    } catch (error) {
      console.error("Error fetching products", error);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  const handleCreate = async () => {
    try {
      await api.post('/products', {
        ...newProduct,
        price: parseFloat(newProduct.price)
      });
      setNewProduct({ name: '', description: '', price: '' });
      fetchProducts(); // Refresh list (cache should be evicted)
    } catch (error) {
      console.error("Error creating product", error);
    }
  };

  return (
    <Container maxWidth="md">
      <Box sx={{ my: 4 }}>
        <Typography variant="h3" component="h1" gutterBottom>
          Electronic Store
        </Typography>

        <Paper sx={{ p: 2, mb: 4 }}>
          <Typography variant="h5" gutterBottom>Add Product</Typography>
          <Grid container spacing={2}>
            <Grid item xs={12} sm={4}>
              <TextField
                fullWidth
                label="Name"
                value={newProduct.name}
                onChange={(e) => setNewProduct({...newProduct, name: e.target.value})}
              />
            </Grid>
            <Grid item xs={12} sm={4}>
              <TextField
                fullWidth
                label="Description"
                value={newProduct.description}
                onChange={(e) => setNewProduct({...newProduct, description: e.target.value})}
              />
            </Grid>
            <Grid item xs={12} sm={2}>
              <TextField
                fullWidth
                label="Price"
                type="number"
                value={newProduct.price}
                onChange={(e) => setNewProduct({...newProduct, price: e.target.value})}
              />
            </Grid>
            <Grid item xs={12} sm={2} display="flex" alignItems="center">
              <Button variant="contained" onClick={handleCreate}>Add</Button>
            </Grid>
          </Grid>
        </Paper>

        <Typography variant="h5" gutterBottom>Product List</Typography>
        <Grid container spacing={2}>
          {products.map((p) => (
            <Grid item xs={12} sm={6} md={4} key={p.id}>
              <Paper sx={{ p: 2 }}>
                <Typography variant="h6">{p.name}</Typography>
                <Typography variant="body2" color="text.secondary">{p.description}</Typography>
                <Typography variant="body1" sx={{ mt: 1 }}>${p.price}</Typography>
              </Paper>
            </Grid>
          ))}
        </Grid>
      </Box>
    </Container>
  );
}

export default App;
