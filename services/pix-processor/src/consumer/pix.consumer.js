const queue = require('../queue/queue.client');
const pixApi = require('../services/pix-api.service');
const spiService = require('../services/spi.service');

exports.start = () => {
  queue.consume('PIX_CREATED', async (pixId) => {

    const started = await pixApi.tryStartProcessing(pixId);

    if (!started) {
      console.log(`PIX ${pixId} já processado. Ignorando.`);
      return;
    }

    try {
      await spiService.simulate(pixId);
      await pixApi.updateStatus(pixId, 'COMPLETED');
    } catch (err) {
      await pixApi.updateStatus(pixId, 'FAILED');
      throw err;
    }
  });
};
