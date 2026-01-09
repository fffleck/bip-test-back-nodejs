1. Cliente envia solicitação PIX
2. API valida e persiste
3. Evento publicado na fila
4. Processor consome evento
5. Simula SPI
6. Atualiza status


## Diagrama de Sequência — Fluxo Pix

Cliente -> pix-api-node: POST /pix
pix-api-node -> pix-api-java: createPayment(amount)
pix-api-java -> DB: INSERT pix_payment (RECEIVED)

pix-api-node -> RabbitMQ: publish PIX_CREATED(id)

RabbitMQ -> pix-processor: PIX_CREATED(id)
pix-processor -> pix-api-java: updateStatus(PROCESSING)
pix-processor -> SPI: simulate()
pix-processor -> pix-api-java: updateStatus(COMPLETED)

pix-api-java -> DB: UPDATE pix_payment.status
