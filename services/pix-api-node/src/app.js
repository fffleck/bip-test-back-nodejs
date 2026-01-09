const express = require('express');
const pixController = require('./controllers/pix.controller');

const app = express();
app.use(express.json());
app.post('/pix/transfer', pixController.transferir);

module.exports = app;
