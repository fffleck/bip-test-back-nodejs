const request = require('supertest');
const app = require('../src/app');

jest.mock('../src/services/pix.service', () => ({
  transferir: jest.fn().mockResolvedValue()
}));

describe('PIX Controller', () => {
  it('deve retornar 200 em transferencia valida', async () => {
    await request(app)
      .post('/pix/transfer')
      .send({ origemId: 1, destinoId: 2, valor: 10 })
      .expect(200);
  });
});
