# Um levantamento de requisitos para um sistema de conversão de moedas deve identificar as funcionalidades, regras de negócio e requisitos técnicos necessários para atender às necessidades dos usuários.
1. Objetivo do Sistema 
   Desenvolver uma aplicação capaz de converter valores entre diferentes moedas utilizando taxas de câmbio atualizadas, fornecendo resultados rápidos e confiáveis.

2. Requisitos Funcionais
   RF01 – Seleção de moedas
   O sistema deve permitir ao usuário selecionar a moeda de origem e a moeda de destino.
   Exemplos: Real (BRL), Dólar (USD), Euro (EUR), Libra Esterlina (GBP), Iene (JPY).
   RF02 – Inserção do valor
   O sistema deve permitir a entrada do valor a ser convertido.
   RF03 – Conversão de moedas
   O sistema deve calcular automaticamente o valor convertido com base na cotação vigente.
   RF04 – Exibição do resultado
   O sistema deve apresentar:
   Valor informado;
   Moeda de origem;
   Moeda de destino;
   Taxa de câmbio utilizada;
   Valor convertido.
   RF05 – Atualização das cotações
   O sistema deve obter as taxas de câmbio por meio de uma API externa.
   RF06 – Histórico de conversões
   O sistema deve armazenar e permitir a consulta das conversões realizadas.
   RF07 – Inversão de moedas
   O sistema deve permitir a troca rápida entre moeda de origem e moeda de destino.
   RF08 – Pesquisa de moedas
   O sistema deve disponibilizar busca por nome ou código da moeda.
   RF09 – Conversão em tempo real
   O sistema deve atualizar os valores conforme a cotação mais recente disponível.
3. Requisitos Não Funcionais
   RNF01 – Desempenho
   O resultado da conversão deve ser apresentado em até 2 segundos.
   RNF02 – Disponibilidade
   O sistema deve possuir disponibilidade mínima de 99%.
   RNF03 – Usabilidade
   A interface deve ser simples e intuitiva.
   RNF04 – Segurança
   As comunicações com serviços externos devem utilizar HTTPS.
   Os dados armazenados devem ser protegidos contra acesso não autorizado.
   RNF05 – Escalabilidade
   O sistema deve suportar múltiplos usuários simultaneamente.
   RNF06 – Compatibilidade
   O sistema deve funcionar em navegadores modernos e dispositivos móveis.
   RNF07 – Confiabilidade
   Em caso de indisponibilidade da API de câmbio, o sistema deverá informar o usuário e utilizar a última cotação válida armazenada.
4. Regras de Negócio
   Código	Regra
   RN01	O valor informado deve ser maior que zero.
   RN02	A conversão deve utilizar a cotação mais recente disponível.
   RN03	O resultado deve ser exibido com duas casas decimais.
   RN04	Não é permitido converter moedas inexistentes ou indisponíveis.
   RN05	O histórico de conversões deve registrar data e hora da operação.
   RN06	O sistema deve permitir a conversão entre qualquer par de moedas suportadas.
5. Atores do Sistema
   Usuário
   Realizar conversões;
   Consultar histórico;
   Selecionar moedas.
   Administrador
   Configurar APIs de cotação;
   Monitorar disponibilidade do sistema;
   Gerenciar parâmetros e logs.
6. Requisitos de Integração
   Integração com APIs de câmbio (Banco Central, ExchangeRate API, Open Exchange Rates, entre outras).
   Banco de dados para armazenamento do histórico de conversões.
   Possibilidade de integração futura com sistemas financeiros.
7. Casos de Uso Principais
   Converter moedas
   Usuário informa o valor.
   Seleciona moeda de origem e destino.
   Sistema consulta a cotação.
   Sistema apresenta o valor convertido.
   Consultar histórico
   Usuário solicita o histórico.
   Sistema exibe as conversões anteriores.
   Atualizar cotações
   Sistema consulta periodicamente a API de câmbio.
   Armazena as taxas atualizadas.