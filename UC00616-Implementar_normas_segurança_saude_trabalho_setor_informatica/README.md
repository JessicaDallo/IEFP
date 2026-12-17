# Bloco 1 — Conceitos-base + Legislação

## 1. conceitos fundamentais de SST (segurança e saúde de trabalho)

### perigo vs risco

- perigo ⇒ fonte dom potencial para causar dano, é a coisa em si.
    - exemplos ⇒ um cabo elétrico danificado; um servidor de 40 kg; um piso molhado; um monitor mal posicionado; um prazo apertado
- risco ⇒ probabilidade x severidade de um dano. É uma combinação entre a chance de acontecer e a gravidade se acontecer.
    - exemplos ⇒ o cabo danificado  tem probabilidade alta causar um choque e severidade alta (pode ser letal) → risco elevado. Já um piso molhado num corredor pouco usado tem probabilidade menor.
- regra prática ⇒ o perigo existe sempre (é intrinseco); o risco pode ser gerido, reduzido, eliminado ou transferido

### avaliação de risco

processo em três passos:

- identificar o perigo (o que pode causar dano?)
- classificar o risco (probabilidade x severidade → baixo, médio, alto)
- mitigar (eliminar, substituir, proteger coletivamente, proteger individualmente, formar)

### EPI VS EPC

- EPI ⇒ Equipamento de proteção individual: protege uma pessoa. EX: luvas anti-estáticas, óculos, calçados antiderrapante, pulseira anti-estática.
- EPC ⇒  equipamento de proteção coletiva: protege todos. EX: ventilação, barreiras físicas, extintores, sinalização, corredores livres

Principio hierárquico ⇒  a proteção coletiva tem sempre rpioridade sobre a individual (está no principio nº10 dos 11 principios da prevenção). O EPI é a ultima linha de defesa.

### acidente de trabalho vs doença profissional

acidente de trabalho  ⇒ acontece no local e tempo de trabalho (evento súbito). EX: choque elétrico ao mexer numa PDU, entorse ao levantar uma UPS.

doença profissional ⇒ resultado da atividade ao longo do tempo (exposição prolongada) EX: tendinite, lombalgia síndrome do túnel cárpico, burnout.

## **2. Cadeia do acidente (modelo dos slides)**

> `Condição ambiente  →  Ato inseguro  →  Quase acidente  →  Acidente`
> 
- condição do ambiente - o que está errado no meio  (ex.: piso escorregadio, cabo solto, iluminação fraca).
- **Ato inseguro** — comportamento de risco (ex.: passar por cima do cabo, não usar pulseira anti-estática).
- **Quase acidente** — escapou por pouco (ex.: tropeçou mas não caiu; faísca mas sem incêndio).
- **Acidente** — o dano concretizou-se.

### por que é que os quase acidentes não são reportados?

- Vergonha ou medo de represálias
- Sensação de que "não foi nada"
- Falta de cultura de reporte
- Falta de canal acessível

**Ponto-chave:** o **quase acidente** é o sinal de alarme mais barato que existe. Se for reportado e investigado, evita o acidente. É por isso que os planos de segurança criam canais de reporte (ex.: alertas internos na intranet).

### 3. Legislação portuguesa — o quadro geral

| Norma | O que estabelece |  |
| --- | --- | --- |
| **Lei 102/2009** | Regime jurídico da promoção da SST — a **lei-quadro** em Portugal. Define direitos e deveres de empregadores e trabalhadores, organização dos serviços de SST, representantes, formação, etc. |  |
| **DL 347/93** | Prescrições mínimas em **locais de trabalho** (espaços, iluminação, ventilação, temperatura, instalações sanitárias). |  |
| **Portaria 989/93** | Requisitos para **postos de trabalho com equipamento de visualização** (monitores, ecrãs) — ergonomia, pausas, avaliação do posto. |  |
| **DL 50/2005** | **Equipamentos de trabalho** — requisitos de segurança na utilização de máquinas e equipamentos. |  |
| **NP 4397 / ISO 45001** | **Normas de gestão SST** — sistemas de gestão, melhoria contínua, participação dos trabalhadores (a ISO 45001 substitui a NP 4397 na prática). |  |

**Dica de memorização:**

- **102/2009** = *a mãe de todas* (lei-quadro)
- **347/93** = *o sítio* (locais)
- **989/93** = *o ecrã* (visualização)
- **50/2005** = *a máquina* (equipamentos de trabalho)
- **ISO 45001** = *a gestão* (sistema)

## 4. Normativos técnicos específicos para ambientes informáticos

Para além do quadro geral, o setor de IT exige normas técnicas especializadas:

### EM 50110 — Operações em Instalações Elétricas

- Regula **intervenções em sistemas energizados**.
- Define requisitos para **trabalhos sob tensão**.
- Estabelece **delimitação de zonas de perigo**.
- Classifica os **trabalhadores qualificados** (quem pode intervir e em que condições).
- Aplicação em IT: intervenções em PDUs, quadros elétricos, UPS, racks energizados.

### Diretiva 90/270/CEE — Trabalho com Ecrãs de Visualização

- Transposta para o direito nacional (Portaria 989/93).
- Impõe **obrigações ergonómicas** ao empregador.
- Afeta diretamente **programadores, operadores de helpdesk e analistas**.
- Cobre: conceção do posto, iluminação, reflexos, pausas, avaliação da visão, formação.

### Normas internacionais de data centers

- **ASHRAE Thermal Guidelines** — recomendações de temperatura e humidade.
- **ISO/IEC 30334** — eficiência energética e **controlo térmico** em datacenters.
- Aplicação: garantir que os equipamentos não sobreaquecem e que o consumo é eficiente.

### Boas práticas de cabling management

- Cabos organizados em **calhas** e **etiquetados**.
- Reduzem **risco de queda** (tropeções) e **curto-circuitos**.
- Melhoram a segurança operacional e a manutenção.

### Regulamentos de segurança contra incêndios

- Aplicáveis a **equipamentos elétricos e sistemas informáticos**.
- Incluem extintores adequados (CO₂/pó), deteção de fumo, extinção por gás inerte em datacenters.

---

## 5. Exemplos aplicados (para fixar)

| Situação | Perigo | Risco | Norma/medida |
| --- | --- | --- | --- |
| Cabo de alimentação rachado | Fonte de eletricidade | Choque elétrico (alto) | EM 50110; substituição imediata |
| Monitor a 30 cm dos olhos | Postura forçada | Fadiga visual, cervicalgia | Diretiva 90/270/CEE; Portaria 989/93 |
| Servidor de 40 kg levantado sozinho | Carga excessiva | Entorse/lombalgia | DL 50/2005; regra das 2 pessoas |
| Rack com cabos ao chão | Obstáculo | Tropeção/queda | Cabling management; calhas anti-trip |
| Datacenter a 35 °C | Calor | Sobreaquecimento, avaria | ASHRAE / ISO/IEC 30334 |

## Resumo do Bloco 1

1. **Perigo** = fonte; **Risco** = probabilidade × severidade.
2. **Avaliação de risco** = identificar → classificar → mitigar.
3. **EPC** > **EPI** (proteção coletiva primeiro).
4. **Cadeia do acidente**: condição ambiente → ato inseguro → quase acidente → acidente; o quase acidente é o sinal de alarme.
5. **Legislação-base**: Lei 102/2009 (quadro), DL 347/93 (locais), Portaria 989/93 (ecrãs), DL 50/2005 (equipamentos), ISO 45001 (gestão).
6. **Normativos IT**: EM 50110 (eletricidade), Diretiva 90/270/CEE (ecrãs), ASHRAE/ISO 30334 (datacenters), cabling management, incêndios.

Com base na sua tabela, na sua temática de EPI (Equipamento de Proteção Individual) e EPC (Equipamento de Proteção Coletiva), e nas Normas Regulamentadoras (NR-06, NR-15 e NR-17), estruturei as medidas de prevenção e proteção aplicáveis a cada risco identificado:

· Postura estática sentada prolongada: Priorize EPC (engenharia/ergonomia), com cadeiras com regulagem de altura e encosto lombar, apoio para os pés e mesas com bordas arredondadas. Como EPI complementar, use apoios de punho para teclado/mouse e mousepad ergonômico. Apoie-se também em medidas organizacionais com pausas ativas e ginástica laboral.
· Configuração incorreta do posto de trabalho: O EPC é essencial com suporte articulado para monitor (topo na linha dos olhos a 50-70 cm) e teclado/mouse ergonômicos. Como EPI opcional, pode-se usar óculos com lentes de filtro azul. Complemente com treinamentos periódicos sobre ergonomia.
· Fadiga ocular: O EPC deve focar no conforto visual, com iluminação adequada (evitando ofuscamento) e filtros anti-reflexo na tela. O EPI indicado é o uso de óculos de grau (caso haja prescrição médica). Organize a rotina com pausas de 10 minutos a cada 50 minutos de trabalho.
888

Espero que essas informações ajudem a completar seu trabalho com precisão técnica! Se precisar de mais algum esclarecimento, é só me perguntar.
Bloco 2 — Segurança comportamental + Incapacidades + 11 Princípios
1. Segurança comportamental

A segurança comportamental parte do princípio de que os trabalhadores têm controlo direto sobre muitos dos comportamentos de risco que adotam (atalhos, transportar cargas excessivas, não usar EPI), mesmo quando esses comportamentos contrariam as políticas formais de SST da organização.
Por que razão ocorrem comportamentos inseguros? (8 razões dos slides)
Razão	Explicação
Pressão do tempo	Cumprir prazos leva a atalhos e práticas menos seguras, na crença de que aumentam a produtividade.
Interpretação incorreta de procedimentos	Instruções mal compreendidas geram dúvidas sobre a forma correta e segura de executar tarefas.
Falta de consciencialização	O trabalhador não reconhece os riscos das suas ações ou subestima o perigo por desconhecimento.
Cultura organizacional	Práticas enraizadas ("sempre foi feito assim") perpetuam comportamentos inseguros e dificultam a mudança.
Influência da supervisão	Líderes que desvalorizam a segurança ou privilegiam resultados imediatos levam os trabalhadores a reproduzir esses comportamentos.
Fatores ergonómicos	Equipamentos, ferramentas ou postos mal concebidos induzem posturas inadequadas e aumentam o risco de lesões.
Complacência	A ausência de acidentes anteriores cria falsa sensação de segurança → normalização de práticas de risco.
Perceção de eficiência	Comportamentos inseguros vistos como formas mais rápidas/eﬁcazes de realizar tarefas.

Ponto-chave: a segurança comportamental não substitui as medidas técnicas e organizacionais — complementa-as. O comportamento é o último elo da cadeia; se o ambiente e o posto estiverem mal concebidos, a formação comportamental não resolve.
2. Cadeia do acidente (revisão integrada)
text

Condição ambiente → Ato inseguro → Quase acidente → Acidente

    Condição do ambiente — o que está errado no meio (piso escorregadio, cabo solto, iluminação fraca).

    Ato inseguro — comportamento de risco (passar por cima do cabo, não usar pulseira anti-estática).

    Quase acidente — escapou por pouco (tropeçou mas não caiu; faísca sem incêndio).

    Acidente — o dano concretizou-se.

Por que os quase acidentes não são reportados?

    Vergonha ou medo de represálias

    Sensação de que "não foi nada"

    Falta de cultura de reporte

    Falta de canal acessível

Ponto-chave: o quase acidente é o sinal de alarme mais barato que existe. Se for reportado e investigado, evita o acidente. Por isso os planos de segurança criam canais de reporte (ex.: alertas internos na intranet).
3. Acidentes de trabalho — incapacidades
text

ACIDENTE DE TRABALHO
├── INCAPACIDADE TEMPORÁRIA (IT)
│   ├── ABSOLUTA (ITA) — não pode trabalhar de todo, temporariamente
│   └── PARCIAL (ITP) — pode trabalhar parcialmente, temporariamente
└── INCAPACIDADE PERMANENTE (IP)
    ├── PARCIAL (IPP) — sequelas permanentes, mas mantém capacidade para o trabalho habitual
    ├── ABSOLUTA TOTAL E QUALQUER TRABALHO (IPATQT) — não pode exercer qualquer trabalho
    └── ABSOLUTA TOTAL TRABALHO HABITUAL (IPATH) — não pode exercer o trabalho habitual, mas pode exercer outro

Distinção essencial:

    Acidente de trabalho → evento súbito, no local e tempo de trabalho (choque elétrico ao mexer numa PDU, entorse ao levantar uma UPS).

    Doença profissional → resultado da atividade ao longo do tempo (tendinite, lombalgia, síndrome do túnel cárpico, burnout).

4. Os 11 princípios gerais da prevenção
Nº	Princípio	Aplicação em IT
1	Evitar os riscos	Eliminar a fonte: substituir cabos danificados, remover obstáculos do piso.
2	Planificar a prevenção	Integrar a SST no planeamento desde o início (novos racks, salas técnicas).
3	Identificação dos riscos previsíveis	Avaliar riscos antes de intervenções (trabalhos em tensão, movimentação de cargas).
4	Integração da avaliação dos riscos	A avaliação de riscos faz parte da gestão normal da organização.
5	Combate aos riscos na origem	Atuar na fonte (ventilação adequada, cablagem organizada) e não apenas no efeito.
6	Assegurar que exposições a agentes químicos, físicos, biológicos e fatores psicossociais não constituem risco	Controlo térmico em datacenters, ruído de servidores, fatores psicossociais (burnout).
7	Adaptação do trabalho ao Homem	Ergonomia do posto, conceção de tarefas, ritmos adequados.
8	Adaptação à evolução da técnica	Atualizar equipamentos e procedimentos com a evolução tecnológica.
9	Substituição por menos perigoso	Substituir equipamentos/processos por alternativas mais seguras.
10	Priorização da proteção coletiva	EPC > EPI — a proteção coletiva tem sempre prioridade sobre a individual.
11	Elaboração de instruções adequadas	Instruções claras, formação, procedimentos escritos e acessíveis.

Regra prática: o perigo existe sempre (é intrínseco); o risco pode ser gerido, reduzido, eliminado ou transferido. A hierarquia de mitigação é: eliminar → substituir → proteger coletivamente → proteger individualmente → formar.
Bloco 3 — Ergonomia + Saúde mental
1. Posto ergonómico
Elemento	Requisito
Cadeira	Altura ajustável, encosto lombar, apoio de braços.
Mesa	Altura adequada (~70–75 cm); cotovelos a 90°.
Monitor	~50–70 cm dos olhos; topo do ecrã ao nível dos olhos.
Teclado/rato	Teclado ergonómico; rato com punho neutro.
Iluminação	Difusa, sem reflexos no ecrã.
Pés	Apoiados no chão ou em apoio.
Pausas	5–10 min a cada hora.
2. Os 7 erros no escritório (dos slides)

    Mesa muito alta — prejudica ombros e braços; cotovelos devem estar a 90°.

    Não encostar a coluna na cadeira — encosto e apoio lombar devem ser usados; evita dores lombares.

    Ar-condicionado acima da mesa — posicionamento e temperatura inadequados causam desconforto; evitar correntes de ar diretas.

    Reflexo da luz na tela do computador — monitor mal orientado causa reflexos e fadiga visual.

    Comida em cima da mesa — refeições no posto de trabalho atraem pragas e aumentam risco de sujidade; pausa e local adequado.

    Pouco espaço embaixo da mesa — espaço insuficiente para pernas e cadeira; dificulta postura adequada.

    Pescoço inclinado para falar ao telefone — usar auscultador/headset; evita lesões cervicais.

3. Pausas e exercícios
Norma "20-20-20"

    A cada 20 minutos, olhar para algo a 20 pés (≈ 6 m) durante 20 segundos.

    Reduz fadiga ocular e secura.

Alongamentos

    Exercícios de alongamento das mãos, pescoço e costas a cada hora.

    Sequência típica: extensão dos dedos e punhos, flexão dos dedos, rotação de ombros e pescoço, flexão da perna e extensão das costas.

Principais lesões em IT

    Síndrome do túnel cárpico (compressão do nervo mediano no punho)

    Tendinite (inflamação de tendões por movimentos repetitivos)

    Lombalgia (dores lombares por postura e movimentação de cargas)

    Fadiga visual (astenopia)

Ponto-chave: prevenir custa minutos por dia; tratar custa semanas de afastamento.
4. Saúde mental
Burnout — sinais de alerta

    Exaustão emocional persistente

    Cinismo/despersonalização em relação ao trabalho

    Redução da eficácia profissional

    Sintomas físicos: insónias, dores de cabeça, alterações de apetite

Fatores de risco em contexto IT

    Prazos apertados e pressão contínua

    Trabalho monótono ou repetitivo (helpdesk)

    Isolamento (trabalho remoto sem suporte)

    Falta de controlo sobre o ritmo de trabalho

    Conflito trabalho-família (disponibilidade permanente)

Prevenção

    Pausas regulares e respeito pelos horários

    Definição clara de prioridades e limites

    Canais de comunicação e apoio psicológico

    Formação de gestores para identificar sinais precoces

    Cultura de reporte sem represálias

Nota: os fatores psicossociais são explicitamente referidos no princípio nº 6 dos 11 princípios da prevenção — não são "menos importantes" que os riscos físicos.
Bloco 4 — Planos de segurança + Infraestruturas
1. Plano de segurança do estabelecimento

As medidas do plano devem funcionar como respostas práticas e tecnicamente fundamentadas aos perigos identificados, garantindo ambientes de trabalho organizados e previsíveis. Em contexto informático, distribuem-se por 4 grandes domínios:
Domínio	Exemplos
Medidas de proteção coletiva	Sistemas de ventilação adequados, barreiras físicas, corredores de circulação livres, extintores apropriados aos equipamentos instalados, iluminação adequada.
Medidas de proteção individual	EPI pertinentes em operações específicas: luvas antiestáticas, calçado antiderrapante, óculos de proteção.
Medidas organizacionais	Delimitação de acessos, formação sistemática, regras claras sobre intervenções em equipamentos energizados, protocolos de reporte.
Medidas técnicas	Inspeções periódicas, manutenção preventiva de UPS e servidores, monitorização de temperatura, verificação de integridade da cablagem.
2. Plano de prevenção de acidentes — checklist antes de operações técnicas
Elemento a verificar	Pergunta orientadora	Estado
Área de trabalho livre	Estão presentes obstáculos, cabos soltos ou equipamentos no piso?	☐ Sim ☐ Não
Estado dos equipamentos	Há sinais de desgaste, ruído anormal ou aquecimento?	☐ Sim ☐ Não
Iluminação	A luminosidade é suficiente para o tipo de intervenção?	☐ Sim ☐ Não
Postura e ergonomia	O técnico consegue manter uma postura estável?	☐ Sim ☐ Não
Ferramentas	As ferramentas estão limpas, íntegras e adequadas?	☐ Sim ☐ Não
3. Plano de prevenção de incêndios — checklist em salas técnicas
Elemento crítico	Ação preventiva	Estado
Cablagem organizada	Verificar se não existem cabos comprimidos ou enrolados	☐ Conforme
Ventilação	Garantir fluxo adequado e ausência de obstruções	☐ Conforme
Temperatura	Avaliar se os valores se mantêm estáveis	☐ Conforme
Extintores adequados	Confirmar presença de extintores CO₂ ou pó químico apropriado	☐ Conforme
Materiais inflamáveis	Remover embalagens, papéis ou líquidos próximos de equipamentos	☐ Conforme

Nota: em datacenters, a extinção por gás inerte é preferível à água (danifica equipamentos). Extintores CO₂ são adequados para equipamentos elétricos.
4. Plano de evacuação — sinalização essencial
Tipo de sinalização	Finalidade	Local ideal
Saída de emergência	Guiar a direção do fluxo	Corredores, portas técnicas
Pictograma de escada	Assinalar troços verticais	Acesso a pisos superiores/inferiores
Ponto de encontro	Convergência e controlo	Exterior do edifício
Extintores e alarmes	Apoio à intervenção inicial	Proximidade de salas técnicas
5. Plano contra roubos — controlo de equipamentos portáteis
Elemento a verificar	Pergunta-chave	Estado
Armazenamento seguro	O equipamento foi guardado em local trancado?	☐ Sim ☐ Não
Registo documental	O levantamento foi registado?	☐ Sim ☐ Não
Supervisão	O dispositivo nunca foi deixado sem vigilância?	☐ Sim ☐ Não
Transporte	Foram utilizadas medidas de transporte seguro?	☐ Sim ☐ Não
6. Boas práticas de infraestruturas
Cabling management

    Cabos organizados em calhas e etiquetados.

    Reduzem risco de queda (tropeções) e curto-circuitos.

    Melhoram a segurança operacional e a manutenção.

    Evitar cabos comprimidos ou enrolados (risco de sobreaquecimento).

Racks

    Corredores de circulação livres.

    Barreiras físicas e delimitação de acessos.

    Ventilação adequada (fluxo de ar quente/frio).

    Inspeções periódicas e manutenção preventiva.

Ventilação e controlo térmico

    ASHRAE Thermal Guidelines — recomendações de temperatura e humidade.

    ISO/IEC 30134 — eficiência energética e controlo térmico em datacenters.

    Monitorização contínua de temperatura; alarmes para desvios.

Prevenção de incêndios

    Extintores adequados (CO₂/pó químico).

    Deteção de fumo.

    Extinção por gás inerte em datacenters.

    Remoção de materiais inflamáveis próximos de equipamentos.

Bloco 5 — Equipamento + Datacenters + Direitos/deveres
1. Antes de abrir um PC — procedimentos de segurança
Passo	Procedimento
1. Desligar da corrente	Remover cabo de alimentação; nunca abrir com o equipamento energizado.
2. Descarga eletrostática (ESD)	Usar pulseira anti-estática ligada a ponto de terra; tocar na chapa do chassis antes de manusear componentes.
3. Verificar estado dos cabos	Cabos rachados ou danificados → substituir imediatamente (risco de choque).
4. Ferramentas adequadas	Ferramentas isoladas, limpas e íntegras.
5. Área de trabalho livre	Sem obstáculos, cabos soltos ou líquidos próximos.
6. Iluminação adequada	Luminosidade suficiente para a intervenção.
7. Postura estável	Evitar posturas forçadas; usar bancada adequada.

EPI relevante: pulseira anti-estática, luvas antiestáticas, óculos de proteção (em operações com risco de projeção).

EPC relevante: tapete anti-estático, ventilação, sinalização, barreiras físicas.
2. Movimentação manual de cargas
Regra	Aplicação
Avaliar a carga	Servidor de 40 kg → não levantar sozinho.
Regra das 2 pessoas	Cargas excessivas → pedir ajuda.
Postura	Joelhos fletidos, costas direitas, carga junto ao corpo.
Equipamento auxiliar	Carrinho, empilhador, cintas.
EPI	Calçado antiderrapante, luvas.

Risco associado: entorse, lombalgia, hérnia discal. Norma: DL 50/2005 (equipamentos de trabalho) + princípios gerais de prevenção.
3. Controlo ambiental de datacenter
Parâmetro	Recomendação	Norma
Temperatura	Faixa recomendada pela ASHRAE (tipicamente 18–27 °C, com margens)	ASHRAE Thermal Guidelines
Humidade	Controlo para evitar condensação e eletricidade estática	ASHRAE
Eficiência energética	Monitorização e otimização	ISO/IEC 30134
Ventilação	Fluxo adequado, ausência de obstruções	Boas práticas
Cablagem	Organizada, etiquetada, sem cabos comprimidos	Cabling management
Extinção	Gás inerte (datacenters); CO₂/pó (salas técnicas)	Regulamentos de incêndio

Riscos: sobreaquecimento, avaria de equipamentos, curto-circuitos, incêndio. Medidas: monitorização contínua, alarmes, manutenção preventiva de UPS e servidores, inspeções periódicas.
4. Direitos e deveres do trabalhador (Lei 102/2009)
Direitos

    Receber formação adequada em SST

    Ser informado sobre os riscos e as medidas de prevenção

    Ter acesso à avaliação de riscos do seu posto

    Participar na prevenção (representantes de SST)

    Interromper a atividade em caso de perigo grave e iminente

    Receber vigilância da saúde adequada

    Usar EPI fornecido gratuitamente pelo empregador

Deveres

    Cumprir as normas e procedimentos de SST

    Usar corretamente o EPI e o EPC

    Reportar perigos, quase acidentes e acidentes

    Participar em formação e ações de prevenção

    Não interferir com dispositivos de segurança

    Zelar pela sua própria segurança e pela de terceiros

Deveres do empregador

    Garantir condições de SST em todos os aspetos relacionados com o trabalho

    Avaliar os riscos e definir medidas de prevenção

    Fornecer EPI gratuitamente e garantir a sua manutenção

    Promover formação e informação

    Organizar serviços de SST

    Reportar acidentes de trabalho

5. Síntese integradora dos 5 blocos
Bloco	Conceitos-chave
1	Perigo vs risco; avaliação de risco; EPI vs EPC; acidente vs doença profissional; legislação-base (Lei 102/2009, DL 347/93, Portaria 989/93, DL 50/2005, ISO 45001); normativos IT (EN 50110, Diretiva 90/270/CEE, ASHRAE, cabling management).
2	Segurança comportamental (8 razões); cadeia do acidente; quase acidente; IT/IP e subcategorias; 11 princípios gerais da prevenção (EPC > EPI).
3	Posto ergonómico; 7 erros no escritório; regra 20-20-20; alongamentos; lesões em IT; burnout e fatores psicossociais.
4	Plano do estabelecimento (4 domínios); checklists de acidentes, incêndios, evacuação, roubos; cablagem, racks, ventilação.
5	Antes de abrir um PC (ESD, desligar, ferramentas); movimentação de cargas; controlo ambiental de datacenter; direitos e deveres (Lei 102/2009).

Fio condutor: o perigo é intrínseco; o risco gere-se. A proteção coletiva vem primeiro; o comportamento é o último elo — mas é o que exige cultura, formação e supervisão coerente. O quase acidente é o sinal de alarme mais barato: reportar é prevenir.
ao
