Decisões arquiteturais.

O processamento do Pix deve seguir rigorosamente o fluxo abaixo:

    1. Cliente envia solicitação Pix
    2. API valida e persiste o pagamento
    3. Evento é publicado na fila
    4. Processor consome o evento
    5. SPI é simulado
    6. Status do pagamento é atualizado

## Arquitetura

- **pix-api-node**
  - API HTTP
  - Publica eventos
  - Orquestra fluxo

- **pix-api-java**
  - Regra de negócio
  - Persistência
  - Controle transacional
  - Atualização de status

- **pix-processor**
  - Consome fila
  - Simula SPI
  - Atualiza status

- **RabbitMQ**
  - Mensageria
  - Garantia de desacoplamento