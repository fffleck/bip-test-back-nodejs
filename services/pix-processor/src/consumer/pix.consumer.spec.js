const consumer = require('./pix.consumer');
const queue = require('../queue/queue.client');
const pixApi = require('../services/pix-api.service');
const spiService = require('../services/spi.service');

jest.mock('../queue/queue.client');
jest.mock('../services/pix-api.service');
jest.mock('../services/spi.service');

describe('Pix Processor Consumer', () => {

  it('deve processar evento PIX_CREATED seguindo o fluxo correto', async () => {
    const pixId = '123e4567-e89b-12d3-a456-426614174000';

    let handler;
    queue.consume.mockImplementation((_, h) => {
      handler = h;
    });

    consumer.start();

    await handler(pixId);

    expect(pixApi.updateStatus).toHaveBeenNthCalledWith(1, pixId, 'PROCESSING');
    expect(spiService.simulate).toHaveBeenCalledWith(pixId);
    expect(pixApi.updateStatus).toHaveBeenNthCalledWith(2, pixId, 'COMPLETED');
  });

  it('não deve processar o mesmo PIX duas vezes (idempotência)', async () => {
    const pixId = 'pix-123';

    let handler;
    queue.consume.mockImplementation((_, h) => handler = h);

    pixApi.tryStartProcessing
      .mockResolvedValueOnce(true)   // 1ª vez
      .mockResolvedValueOnce(false); // reprocessa

    await consumer.start();

    await handler(pixId);
    await handler(pixId); //reentrega

    expect(spiService.simulate).toHaveBeenCalledTimes(1);
    expect(pixApi.updateStatus).toHaveBeenCalledWith(pixId, 'COMPLETED');
  });

});
