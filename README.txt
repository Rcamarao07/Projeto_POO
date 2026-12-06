PROJETO DE PROGRAMACAO ORIENTADA AOS OBJETOS 2026/2027 - BOX IS MAGIC

Grupo: Caio Moure 138830 / Ricardo Camarao 138832


1. COMO CORRER
--------------
Classe principal: pt.iscte.poo.game.Main
O jogo comeca num menu interativo (rooms/menu.txt):
  - BOX IS RULES e tocar na Box -> mostra as regras do jogo
  - BOX IS PLAY  e tocar na Box -> comeca o jogo no nivel 0

Controlos:
  Setas -> mover o Baba
  R     -> reiniciar o nivel atual (ou o menu)


2. ESTRUTURA DO CODIGO
----------------------
src/pt/iscte/poo/game
  GameEngine  - motor do jogo, segue o padrao singleton (getInstance()).
                Recebe as teclas e os ticks da GUI (Observer), trata do menu,
                da mudanca de nivel, das mortes e do fim do jogo.
  Room        - um nivel: le o ficheiro roomN.txt, guarda a lista de
                GameObject, trata do movimento, das regras e dos ticks.
  Main        - arranque do programa.

src/objects
  Todos os elementos do jogo, as interfaces e as pontuacoes.

docs
  UML.png  - diagrama de classes
  UsoIA    - declaracao de uso de Inteligencia Artificial


3. HIERARQUIA DE CLASSES
------------------------
GameObject (abstrata, implementa ImageTile)
 |-- Wall, CrackedWall, Grass, Dirt        (elementos fixos)
 |-- Hole                                  (fixo, Interactable)
 |-- MobileObject (abstrata)               (elementos que se movem)
 |    |-- Baba                             (o jogador)
 |    |-- Ghost                            (Interactable)
 |    |-- Flag                             (Interactable)
 |    |-- Box, Rock                        (Pushable)
 |    |-- Acid                             (Pushable, Interactable)
 |    |-- Bomb                             (Pushable, Tickable)
 |    |-- Words                            (Pushable)
 |-- Effect (abstrata, Tickable)           (animacoes temporarias)
      |-- BoxSink, RockMelt, Explosion

Enumerados: WordType (cada palavra e o seu papel) e WordProperty
(SUBJECT, VERB, PROPERTY).
Pontuacoes: Score (nome, movimentos, tempo) e HighScores (top 10).


4. OPCOES TOMADAS
-----------------
Interfaces
  - Pushable:     objetos que podem ser empurrados (push).
  - Interactable: objetos que fazem algo a quem entra na sua casa
                  (Hole, Acid, Flag, Ghost).
  - Tickable:     objetos que mudam com o tempo (Bomb e os efeitos).
  A Room so trabalha com estas interfaces, sem saber o tipo concreto do
  objeto. Para acrescentar um objeto novo basta criar a classe e
  implementar a interface certa.

Interacoes sem instanceof
  Cada Interactable chama um metodo do objeto que entrou (fallIntoHole,
  acid, reachFlag, touchGhost). Esses metodos tem um comportamento por
  defeito em MobileObject/GameObject e cada classe so redefine o que muda.
  Exemplos: o Baba morre no buraco, mas a Box tapa o buraco; o acido mata
  o Baba, mas e destruido por uma pedra. O mesmo acontece com
  whenExploded() para a Bomb.

Regras (palavras)
  - A Room guarda as regras ativas num Map<WordType, Set<WordType>>
    (sujeito -> propriedades), por exemplo BOX -> {MOVE, WIN}.
  - As regras sao recalculadas depois de cada movimento: para cada IS,
    verifica-se esquerda/direita e cima/baixo.
  - Cada objeto indica o seu sujeito (getSubject()) e pergunta a Room se
    tem uma propriedade (hasProperty()). Assim a mesma logica serve para a
    Box e para a Rock.
  - Regras em conflito (MOVE + STOP ou MOVE + WIN no mesmo sujeito)
    reiniciam o nivel.
  - Uma palavra nao pode empurrar outra palavra.

Efeitos
  - Effect e uma classe abstrata para animacoes que duram alguns ticks e
    depois se removem sozinhas. As subclasses so indicam a imagem de cada
    frame.


5. ELEMENTOS DO JOGO
--------------------
Personagens
  - Baba: o jogador, controlado pelas setas. Muda de imagem conforme a
    direcao. Morre no buraco, no acido, ao tocar no fantasma ou numa
    explosao, e o nivel reinicia.
  - Fantasma: anda sempre ao contrario do Baba e atravessa paredes.
    Tocar nele mata o Baba; se ele chegar a bandeira o jogador tambem
    perde.

Elementos fixos
  - Chao (Dirt): fundo de todas as casas do mapa.
  - Relva (Grass): decoracao, pode ser atravessada.
  - Parede (Wall): bloqueia o Baba e os objetos (o fantasma atravessa).
    Uma explosao transforma-a em parede rachada.
  - Parede rachada (CrackedWall): pode ser atravessada e resiste a
    explosoes.
  - Buraco (Hole): o Baba morre ao cair. Uma Box empurrada para dentro
    tapa o buraco (animacao da caixa a afundar); os outros objetos
    que caem desaparecem.

Objetos
  - Bandeira (Flag): objetivo do nivel; o Baba ganha ao chegar a ela.
  - Caixa (Box): depende das regras. BOX IS MOVE - pode ser empurrada;
    BOX IS STOP - bloqueia como uma parede; BOX IS WIN - tocar nela
    ganha o nivel. Sem regras pode ser atravessada.
  - Pedra (Rock): empurra-se por defeito. ROCK IS STOP - passa a
    bloquear; ROCK IS WIN - pode ser pisada e tocar nela ganha o nivel.
  - Bomba (Bomb): acende quando o Baba a empurra, pisca e explode ao fim
    de 10 ticks. A explosao destroi os objetos a volta e mata o Baba; o
    chao, a relva, a parede rachada e os efeitos resistem.
  - Acido (Acid): mata o Baba; uma pedra empurrada para cima dele
    destroi-o (animacao da pedra a derreter).

Palavras (Words)
  - BOX, ROCK (sujeitos), IS (verbo), MOVE, STOP, WIN, PLAY, RULES
    (propriedades). Podem ser empurradas para formar frases
    SUJEITO IS PROPRIEDADE. Uma palavra nao empurra outra palavra.

Efeitos
  - Caixa a afundar (BoxSink), pedra a derreter (RockMelt) e explosao
    (Explosion): animacoes temporarias que bloqueiam a casa enquanto
    duram (a explosao nao bloqueia) e depois desaparecem.

Pontuacoes
  - High scores: no fim do jogo e pedido o nome do jogador. As pontuacoes
    sao ordenadas por movimentos e depois por tempo (o tempo no menu nao
    conta) e o top 10 e guardado em highScores.txt.


6. ELEMENTOS ADICIONAIS (PARTE CRIATIVA)
---------------------------------------
  - Menu interativo feito com as proprias regras do jogo (BOX IS PLAY,
    BOX IS RULES), com o ecra de regras.
  - ROCK como palavra-sujeito (ROCK IS STOP, ROCK IS WIN, ...).
  - Animacoes: caixa a afundar no buraco, pedra a derreter no acido,
    explosao e bomba a piscar.
  - Niveis novos (rooms/room3.txt e rooms/room4.txt), alem dos tres
    niveis fornecidos no codigo base.
