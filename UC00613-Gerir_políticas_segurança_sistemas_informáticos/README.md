# O que é Segurança da informação e os 4 pilares

a segurança da informação não é só ter um anti virus. é um conjunto de regras e tecnologias para proteger a informação contra acessos não autorizados. Para isso, ela se baseia em pilares. 

- confidencialidade: É o segredo. A informação só pode ser acessada por quem tem autorização.
    - ex.: seu extrato bancário. só você e o banco podem ver.

imagem.png

- integridade: É a exatidão. A informação não pode ser alterada de forma errada ou por quem não deve
    - ex.: se você transferir  10 euros, o sistema não pode registar 100  euros nem deixar um hacker mudar o valor
- Disponibilidade: É “estar no ar”. A informação  e os sistemas tem que estar acessíveis sempre que você precisar
    - ex.: o site do banco não pode cair justamente na hora que você precisa pagar uma conta
- Autenticidade/responsabilidade: É “quem fez o que”. Garante que a pessoa é realmente quem diz ser e que as ações dela podem ser rastreadas
    - ex.: Ouso de senha + token (2FA) para provar que você é voceê mesmo  acessando o email

# As 3 palavras que todo mundo Confunde

1. VULNERABILIDADE (a porta destrancada): É uma fraqueza no sistema. É a falha.
    1. ex.: Software desatualizado, senhas fracas, falta de criptografia.
2. AMEAÇA (ladrão): É a causa potencial do problema. Alguém ou algo que quer te prejudicar.
    1. Ex.: Cibercriminosos, desastres naturais, erro humano
3. ATAQUE (o roubo acontecendo): É a concretização da ameaça. É o ladrão entretanto pela porta destrancada.
    1. ex.: *:* Malware, Phishing, DoS/DDoS, MitM

# Políticas e Mecanismos

- Políticas de segurança: São as diretrizes escritas da empresa. Define o que pode e o que não pode, quem é responsável e o que fazer se der erro
    - ex.: “É proibido usar pen drivers pessoais nos computadores da empresa”
- Mecanismos de Segurança: são as ferramentas técnicas para fazer a política funcionar
    - ex.: Firewall, Antivírus, Criptografia, Controlos de acesso (senhas), Backups.

# Segurança em sistemas distribuídos

Sistema Distribuído é quando os computadores não estão todos no mesmo lugar, mas trabalham juntos através de uma rede (como internet).

- comunicação segura: Proteger os dados que viajam pela rede (usando criptografia).
- Autenticação e Autorização : Garantir que “quem entra em cada ponta” da rede é quem diz ser.
- Gestão de Sessões: Manter a segurança mesmo se a conexão cair e voltar
- Controlo de Acesso Distribuído: Garantir que as regra de “quem pode ver o que” sejam iguais em todos os computadores ,

# Criptografia e Gestão de Chaves

- Criptografia: É embaralhar a mensagem (texto simples) usando matemática para virar um código secreto (texto cifrado). Só quem tem a “chave” consegue ler.
    - simétrica: usa a mesma chave para trancar e destrancar. (é mais rápida, mas o problema é entregar a chave para as pessoas com seguranças)
    - assimétrica (chave pública):  Usa duas chaves. uma Publica (que todos podem saber, usada para trancar) e uma Privada (só voce tem, usada para destrancar).
- Gestão de chaves: é o ciclo de vida da chave. como você cria, distribui, guarda, troca (rotação) e destrói a chave. Se a chave vazar, a criptografia toda perde o sentido.

# Regras Complementares

- Faça **backup** e deixe em local seguro (se roubarem o PC, você tem cópia).
- Marque seu equipamento com um adesivo distintivo (para não trocar com o do colega).
- Se a polícia apreender o equipamento da empresa, avise a entidade patronal imediatamente.
- Se for forçado a dar senhas/criptografia às autoridades, avise a empresa imediatamente.
- **Ao voltar de viagem:** Não ligue o PC direto na rede da empresa. Antes, passe um antivírus e antispyware.

# **Ameaças Internas vs. Externas**

- Ameaças internas: vêm de dentro da empresa. funcionários atuais, antigos ou parceiros. Pode ser acidental (clicar em link errado) ou intencional (o funcionário quer roubar dados). o perigo é que eles já tem acesso.
- Ameaças externas: Vêm de fora. Hackers (amadores ou profissionais) que exploram falhas na rede ou usam Engenharia Social(enganar os funcionário) para invadir.

# **Vulnerabilidades de Utilizador/Dispositivo vs. Rede**

- formação/concientização: Se o funcionário não sabe o que é pishing, ele clica em tudo (falha humana)
- políticas da organização: se a empresa não tem regras claras, cada um faz o que quer
- equipamentos e software usados: usar o pc velho ou programa pirata (cheio de vírus)
- uso de VPNs:  usar uma VPN duvidosa ou não usar VPN em rede pública
- sites visitados: acessar sites de pirataria, jogos, etc.
- eliminação de dados: jogar o papel com senhas no lixo comum (dumpster diving) ou não apagar o HD direito antes de vender o PC

**No lado da Rede (A infraestrutura)**

- gestão do perímetro: não saber onde começa e onde termina a rede da empresa
- sessões abertas:  deixar o pc logado e sair para o café
- atualizações e equipamentos: não atualizar o roteador ou o windows
- acesso a redes Wifi: usar wi-fi público aberto sem proteção
- firewall: estar desligado  ou mal configurado
- software de supervisão: não monitorar quem entra e sai
- permissões incorretas: dar acesso de “administrador” para estagiário
- **SaaS, PaaS, IaaS (A Nuvem):** São siglas da Computação em Nuvem.
    - *SaaS:* Software pronto (ex: Gmail, Office 365).
    - *PaaS:* Plataforma para criar apps (ex: Google App Engine).
    - *IaaS:* Infraestrutura (ex: alugar um servidor na AWS). O perigo é configurar a nuvem errado e deixar os dados públicos.

# backdoors e rootkits

Esses são dois tipos de **malware (programas maliciosos)** muito perigosos porque se escondem.

- backdoors (portas do fundo) : é um programa que cria um atalho secreto para o invasor entrar no sistema sem precisar de senha
    - **Netbus** e **Back Orifice** (são ferramentas antigas que permitiam controlar o PC à distância)
- rootikits: é um malwere muito furtivo. ele modifica o próprio sistema operacional (as raízes do sistemas) para se esconde. ele cria backdoors e esconde os arquivos do vírus para que o antivírus não veja
    - zeus (famoso por roubar senhas de bancos) e stuxnet (um vírus de nível militar que atacou centrifugas nucleares do irã)

# técnicas de ataque (engenharia social)

> aqui não é sobre vírus mas sim enganar as pessoas (o elo mais fraco)
> 
- engenharia social: manipular psicologicamente a pessoa para ela entregar dados
    - ex.: falso suporte do banco ligando e pedindo a sua senha
- shouder surfing : olhar por cima do ombro, a pessoa digitando a senha no ónibus/aeroporto, lugares públicos
- dumpster diving: procurar lixo da empresa papeis com senhas notas fiscais ou dados
- falsificação de imagem/identidade : criar perfil falso no Linkedin ou usar fotos de outra pessoa
- piggybacking ou tailgating: alguém espera um funcionário passar a porta com o crachá e entra atrás dele dizendo “esqueci o meu ou carregando caixas para aparecer inofensivo

# ATAQUES A COMPUTADORES E REDE

- vírus : precisa de um arquivo para esconder.
    - ex: você baixa uma musica e o vírus está lá. Se você não executar a musica, ele não faz nada
- worms(replicar): não precisa de hospedeiro. Ele se espalha pela rede sozinho, de PC em PC, muito rápido
- Cavalos de Troia (walware): parece um progara inutil
    - ex: um jogo ou um limpador de tela, mas no fundo é um virus
- Timers e Ransomware: o Ransomwere criptograva seus dados e pede um “resdate” (dinheiro) para liberar. o “Timer” é o tempo que ele dá antes de pagar tudo
- DoS e DDoS (negação de serviço)
    - DoS: mandar milhares de acessos falsos para derrubar um site
    - DDoS: a mesma coisa, mas usando computadores zombes ao mesmo tempo (distribuído). derruba o site

# ATAQUES A REDE  E WI-FI

- Spoofing (falsificação) = falsificar o endereço de IP ou MAC para se passar por outro computador e enganar o sistema
- MAC Flood = inundar a tabela do switch com os endereços falsos até ele “entrar em pânico”  e começar a transmitir os dados para todos (como um megafone na sala).
- Loggers = são programas (ou pen drives) que gravam tudo o que voce digita no teclado.
- Hotspots = redes de WI-FI publicas são perigosas, pois voce não sabe quem está capturando seus dados.
- Bluejacking e Bluesnarfing = ataques via Bluetooth. o bluejacking manda mensagens indesejadas. O Bluesnarfing rouba os dados do celular

# ATAQUES A SITES E WAN

- Injeção (XML, SQL, DLL, LDAP) = é quando o atacante insere um “comando” falso dentro de uma caixinha de texto de um site para enganar o banco de dados e roubar informações.
- Buffer Overflow (buffer) = mandar tanta informação de uma vez (mais do que o sistema aguenta) que o programa “quebra” e o hacker consegue executar comandos.
- SPAM =  Emails não solicitados (aqueles que você ganhou um prémio”).
- Phishing e suas variações
    - Phishing = emails falsos
    - Vishing = phishing por voz (ligação telefónica)
    - Pharming = modificar o DNS para te levar a um site que parece real
    - Whaling (Baleia) = phishing focado em “peixes grandes”, ou seja, CEO’s e diretores de empresas

verificar entendimento tirar duvidas e continuar 

# MEDIDAS DE PROTEÇÃO

O que fazer para se proteger

- Emails / redes sociais: cuidado com o que compartilha e com links que clica
- criptografia: usar para proteger dados
- cloud: configurar bem a nuvem (não deixar pastas publicas)
- media amovível: pen drives e HDs externos (cuidado com o que conecta)
- destruição de dados físicos : triturar papéis, destruir  HD’s antigos
- controle de acesso (senha e A2F): usar senhas fortes e A2F (autenticação de dois fatores - aquele token ou SMS além da senha)

# GESTÃO DE RISCOS

Quando a empresa identifica um risco, ela tem 4 opções

1. Aceitação: a empresa aceita o risco (ex: “é muito caro proteger isso, então vamos conviver com o risco”).
2. Prevenção: tomar medidas para que o risco não aconteça (ex: instalar antivírus)
3. Redução: diminuir o impacto se o risco acontecer (ex: fazer backups para não perder tudo)
4. Transferência: passar o risco para outra pessoa (ex: contratar um seguro)
- Contramedida: a ação que você toma para proteger o ativo (ex: o antivírus é uma contra medida)
- Impacto: o dano que a ameaça causa (ex: perder 1 milhão de euros)

# OS HACKERS (chapéus)

1. chapéu branco  (white hat): é o “mocinho”. ele é um especialista contratado (ou age eticamente) para testar a segurança e avisar a empresa das falhas (Pentesters).
2. chapéu cinza (grey hat): é o “meio termo”. Ele invade sem permissão, mas não rouba nada. Ele apenas encontra a falha e avisa a empresa (às vezes pedindo uma recompensa).
3. chapéu preto (black hat): é o “vilão”. Ele invade para roubar, destruir ou fazer chantagem. É o cibercriminoso.

# AS NORMAS IEEE 802

O IEEE é o intututo que cria os padrões de rede. A “familia” 802 cuida das redes sem fio.

imagem.png

wiMax = tipo um Wi-Fi de longa distância para cidades.

# WLAN vs. Wi-Fi vs. WECA

- WLAN (wireless LAN): é o conceito técnico. é uma rede local sem fio, criada seguindo a norma IEEE 802.11
- Wi-Fi (wireless fidelity): é o nome comercial (a marca). é o nome que a WECA deu para dizer que um produto é compatível com WLAN
- WECA (wireless ethernet compatibility alliance): é a associação que testa os produtos e dá o selo “Wi-Fi” para garantir que aparelhos de marcas diferentes funcionem juntos.

> a norma técnica é WLAN, a marca é Wi-Fi, quem da o selo é a WECA
> 

# COMO O Wi-Fi FUNCIONA

- frequência = o Wi-Finusa ondas de rádio de baixa frequência. as principais são 2.4GHz e 5GHz
- Licença = como são baixa frequências, não precisam de licença do regulador de comunicações para operar (por isso que qualquer pessoa pode ter um roteador em casa)
- o que é Frequência vc Canal
    - frequência = É a “autoestrada”(ex: 2.4GHz). É a faixa gera
    - Canal = É a “faixa da pista” dentro da autoestrada. a comunicação não ocupa a frequência toda, mas um pedacinho de cerca de 20MHz. se todos usarem o mesmo canal dá interferência.

## TIPOS DE REDES SEM FIO

- Rede estruturada(com ponto de acesso): é mais comum(casa e escritórios). Os APs se conectam a um switch. Cada AP cria uma area de cobertura chamada BSS( basic service set). os APs se ligam pelo DS (distribution system)
- rede em malha(mesh):Os APs se conectam sem fio entre si. É útil para cobrir grandes espaços abertos (praças, centros urbanos) ou para expandir o Wi-Fi em casa sem passar cabo

## ACCESS POINT

- É o aparelho que conecta os usuários à rede
- ele divide a largura de banda entre os usuários (se muita gente usar, fica lento).
- pode ser alimentado por tomada ou pelo cabo de rede (PoE - Power over Ethernet, que passa energia e dados no mesmo cabo)
- pode ser de interior ou exterior, e a potência do sinal pode ser ajustada

## O PROBLEMA DE SEGURANÇA NO Wi-Fi

O grande problema da rede sem fio é que o sinal se espalha pelo ar. Qualquer dispositivo com a tecnologia pode “ouvir” o sinal. Os 4 problemas fundamentais são:

1. autenticação: garantir que quem está se conectando é quem diz ser
2. controlo de acesso: garantir que só quem pode entre na rede 
3. confidencialidade: garantir que ninguém leia os dados (criptografia)
4. integridade: garantir que os dados não sejam alterados 

## MECANISMOS DE SEGURANÇA FRACOS

- Ocultar o SSID: é o nome da rede (ex: “Wi-Fi da empresa”). Esconder o nome não adianta muito, por que o invasor consegue descobrir ”ouvindo” os pacotes
- autenticação por MAC: é uma lista de endereços de placas de redes autorizadas”. Não é seguro por que o invasor pode falsificar um MAC válido (isso se chama MAC spoofing)
- WPS (Wi-Fi protected setup): foi criado para facilitar a conexão (o botão do roteador). É muito vulnerável, pois se o invasor tiver acesso físico ao roteador ele aperta o botão e entra

## A EVOLUÇÃO DA CRIPTOGRAFIA Wi-Fi

- WEP (1999) → O primeiro obsoleto. Facilmente quebrável. A chave é sempre a mesma. NUNCA USE
- WPA (2003) → Melhorou o WEP. Usa o protocolo TKIP (cada protocolo tem uma chave diferente). Já está ultrapassado.
- WPA2-PSK(2004) → PSK significa “Chave Pré-Partilhada”. É o que usamos em casa. Todos os usuários usam a mesma senha. Bom para casa, mas não para empresas grandes.
- WAP2 Enterprise (2004) → Usa um servidor RADIUS (ou Diameter). Cada usuário tem sua própria senha. É o padrão para empresas.
- WAP3 (2018) → O mais recente. Tem chaves mais robustas, criptografias total e proteção contra ataques de “dicionário” (ficar tentando senhas comuns). Está em fase de implementação
- 

## O QUE É UM FIREWALL

Um firewall é um “guarda de trânsito” ou “portaria” da rede. Ele fica entre a sua rede interna (confiável) e a internet (não confiável). Ele monitoriza, filtra e controla o tráfego quem entra e sai com base em regras que voce define 

- Hardware ou Software:
    - Pode ser um aparelho físico (caixinha) ou um programa instalado no PC
- Como funciona:
    - ele olha para cada “Pacote de Dados” e decide: “Deixo passar ou bloqueio?”. Ele decide isso olhando para o IP de origem/destino, as portas do tipo de protocolo.
- O que ele protege:
    - Ameaças Externas:
        - Vírus, Phishing, DoS (impede que o mal entre)
    - Ameaças Internas:
        - Impede que um funcionário mal intencionado envie dados da empresa para fora (exfiltração de dados)

> O firewall é a base, mas hoje em dia precisamos de uma “abordagem em camadas” (segurança e profundidade). Por isso que existem Firewalls modernos com **Inteligência Artificial (IA)** que ajudam a bloquear ataques complexos.
> 

## NAT E VPN

- NAT (network address translation)
    - é o “tradutor” de endereços. Ele permite que vários dispositivos (celular, TV, Pc) usem um unico IP publico para acessar a internet. Isso é bom porque esconde a sua rede interna de ataques diretos (o atacante só vê o IP do roteador, não do seu PC)
- VPN (virtual private Network)
    - é um “túnel criptografado”. ela permite que voce acesse a rede da empresa (privada) estando em casa ou no café, como se estivesse fisicamente lá. Tudo o que voce envia passa por um túnel seguro que ninguém consegue ler.

> A VPN funciona como um "servidor proxy" (uma barreira entre você e a internet).
> 

## A EVOLUÇÃO DO FIREWALL

1ª 1989 ⇒ olhava apenas o IP e a Porta
2ª 2000 ⇒ lembra das conexões mas não vê o conteúdo 
3ª 200x ⇒ intermédio  cliente servidor (HTTP, FT)
4ª 2010+ ⇒ next-generation firewall moderno

## O QUE É UM IDS

 IDS é **Intrusion Detection System (Sistema de Deteção de Intrusões)**.

- DIFERENÇA
    - Firewall BLOQUEIA o tráfego (porta trancada)
    - O IDS DETETA e ALERTA (alarme)
- o IDS monitoriza o tráfego da rede e dos dispositivos procurando por atividades maliciosas, suspeitas ou violações de políticas
- o IDS avisa os administradores (via alerta) ou envia dados para um sistema central (como SIEM, que combina dados de várias fontes para ajudar na resposta)

## COMO O IDS FUNCIONA

Existem três formas principais de deteção

1. deteção baseada em assinatura: 
    1. ele procura por “assinaturas” (padrões) de ataques conhecidos.
    2. É como um antivírus: se ele vê um código malicioso conhecido, ele alerta.
    3. Limitação: só pega ataques que já conhece
2. deteção baseada em anomalias: 
    1. ele usa machine learning para criar um “modelo do que é normal” na rede. 
    2. Se algo sai do padrão  (processo usando muita banda de repente), ele alerta.
    3. Limitação: pode gerar falsos positivos alertar sobre algo que é normal, tipo você acessar um recurso novo pela primeira vez).
3. métodos menos comuns: 
    1. baseada em reputação, bloqueia IP’s maliciosos 
    2. analise de protocolo com estado: foca no comportamento do protocolo (detecta um ataque DoS vendo um único IP fazer milhares de pedidos de conexão TCP em pouco tempo)

## TIPOS DE IDS

Existem 2 tipos principais 

- NIDS (network): monitoriza o tráfego de toda a rede. é colocado em pontos estratégicos (normalmente atrás do firewall)
- HIDS (host) : é instalado em um dispositivo especifico (um servidor, um laptop). Ele monitoriza apenas o que acontece dentro daquele dispositivo. ele tira fotos instantâneas dos arquivos críticos do sistema e compara ao longo do tempo para ver se algo mudou

## TÁTICAS DE HACKERS CONTRA IDS

- DDoS → inundar a rede para o ids não dar conta de analisar tudo
- Spoofing falsificar IP para o IDS não saber quem é o verdadeiro atacante
- fragmentação dividir o ataque em pedaços tão pequenos que o IDS não consegue juntar e detetar
- criptografia se o atacante estiver criptografado, o IDS não consegue ler
- fadiga do operador→ gerar tantos alertas falsos que o operador de segurança se cansa e ignora o alerta verdadeiro
