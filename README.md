# Serviço Auditor DLQ

## mMotivo da Escolha da Hexagonal

A estrutura escolhida para o desenvolvimento do projeto foi a **Arquitetura Hexagonal (Ports & Adapters)** pelos seguintes motivos:

1. **Domínio Consolidado e Familiaridade:** Trata-se do padrão de design de software com maior familiaridade e domínio técnico por parte da equipe, sendo o modelo mais recente praticado em sala de aula durante as últimas auals.

2. **Isolamento de Infraestrutura e Desacoplamento:** A arquitetura garante o isolamento total do "Core" contra mudanças em tecnologias externas. O código que consome as mensagens da AWS e o que salva no banco de dados H2 funcionam como adaptadores independentes. Se houver necessidade de trocar o provedor de nuvem ou o banco de dados no futuro, as regras de negócio não mudaram, reduzindo impactos futures
