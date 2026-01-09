exports.createPix = async (req, res) => {
  const pix = await pixService.create(req.body.amount);
  await queue.publish('PIX_CREATED', pix.id);
  res.status(202).json(pix);
};
