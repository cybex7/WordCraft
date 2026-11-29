package com.example.data.model

object SpanishTranslations {
    val entries: Map<String, OfflineTranslationEntry> = mapOf(
        // Level 1
        "BLOOM" to OfflineTranslationEntry("florecer / floración", "Producir flores o desarrollarse en un estado sano y vibrante.", listOf("florecer", "prosperar", "brotar"), listOf("marchitarse", "decaer", "apagarse")),
        "BOOM" to OfflineTranslationEntry("auge / estruendo", "Un sonido profundo y resonante, o un período de rápido crecimiento.", listOf("impulso", "rugido", "expansión"), listOf("susurro", "caída", "declive")),
        "LOOM" to OfflineTranslationEntry("cernirse / telar", "Aparecer como una silueta grande y difusa, o bastidor para tejer.", listOf("surgir", "alzarse", "asomarse"), listOf("alejarse", "desvanecerse", "encogerse")),
        "MOB" to OfflineTranslationEntry("multitud / turba", "Un grupo grande, ruidoso y desordenado de personas.", listOf("muchedumbre", "gentío", "turba"), listOf("individuo", "soledad")),

        // Level 2
        "PETAL" to OfflineTranslationEntry("pétalo", "Cada una de las piezas suaves y coloridas que forman la flor.", listOf("hoja floral", "corola", "flósculo"), listOf("espina", "tallo", "raíz")),
        "PLATE" to OfflineTranslationEntry("plato / placa", "Recipiente plano para servir comida, o lámina delgada de metal.", listOf("plato", "fuente", "lámina"), listOf("cuenco", "taza")),
        "TALE" to OfflineTranslationEntry("cuento / relato", "Una historia imaginativa o narración transmitida con el tiempo.", listOf("historia", "relato", "fábula"), listOf("hecho", "realidad", "verdad")),
        "LEAP" to OfflineTranslationEntry("salto / saltar", "Brincar una gran distancia o altura con impulso repentino.", listOf("saltar", "brincar", "impulsarse"), listOf("arrastrarse", "tropezar", "detenerse")),
        "PALE" to OfflineTranslationEntry("pálido / tenue", "De color claro o menos intenso de lo habitual, como la luz del alba.", listOf("claro", "tenue", "descolorido"), listOf("vívido", "brillante", "intenso")),

        // Level 3
        "GARDEN" to OfflineTranslationEntry("jardín", "Terreno cuidado destinado a cultivar flores, árboles o vegetales.", listOf("huerto", "patio", "parque"), listOf("desierto", "páramo")),
        "EARN" to OfflineTranslationEntry("ganar / merecer", "Recibir dinero, respeto o recompensa mediante esfuerzo y trabajo.", listOf("obtener", "merecer", "conseguir"), listOf("perder", "malgastar", "ceder")),
        "GRAND" to OfflineTranslationEntry("grandioso / majestuoso", "Impresionante y magnífico en apariencia, escala o estilo.", listOf("magnífico", "majestuoso", "espléndido"), listOf("humilde", "modesto", "común")),
        "RANGE" to OfflineTranslationEntry("cordillera / gama", "Una cadena de montañas, o la variedad total entre dos límites.", listOf("espectro", "alcance", "cadena"), listOf("único", "límite", "punto")),
        "NEAR" to OfflineTranslationEntry("cerca / cercano", "Situado a corta distancia en el espacio o en el tiempo.", listOf("próximo", "cercano", "contiguo"), listOf("lejos", "distante", "remoto")),

        // Level 4
        "SPRING" to OfflineTranslationEntry("primavera / manantial", "Estación tras el invierno cuando brotan las plantas, o fuente natural de agua.", listOf("primavera", "fuente", "salto"), listOf("invierno", "otoño", "caída")),
        "SPIN" to OfflineTranslationEntry("girar", "Dar vueltas rápidamente alrededor de un eje central.", listOf("rotar", "dar vueltas", "remolinar"), listOf("detenerse", "congelarse", "parar")),
        "RING" to OfflineTranslationEntry("anillo / sonar", "Banda circular, o sonido claro y resonante como una campana.", listOf("círculo", "aro", "repique"), listOf("silencio", "cuadrado")),
        "SING" to OfflineTranslationEntry("cantar", "Producir sonidos musicales con la voz formando una melodía.", listOf("entonar", "tararear", "cantar"), listOf("callar", "silenciar", "susurrar")),
        "GRIP" to OfflineTranslationEntry("agarre / sujetar", "Sostener algo con firmeza, o captar por completo la atención.", listOf("sujetar", "asir", "sostener"), listOf("soltar", "dejar caer", "aflojar")),

        // Level 5
        "SAIL" to OfflineTranslationEntry("navegar / vela", "Viajar por el agua impulsado por el viento, o deslizarse con suavidad.", listOf("navegar", "surcar", "deslizarse"), listOf("anclar", "atracar", "hundirse")),
        "LAID" to OfflineTranslationEntry("colocado / tendido", "Pasado de colocar: puesto con suavidad o dispuesto en su lugar.", listOf("colocado", "dispuesto", "posado"), listOf("levantado", "alzado", "retirado")),
        "ISLAND" to OfflineTranslationEntry("isla", "Porción de tierra completamente rodeada de agua.", listOf("islote", "atolón", "cayo"), listOf("continente", "tierra firme")),
        "SAND" to OfflineTranslationEntry("arena", "Granos finos y sueltos de roca desgastada en playas y desiertos.", listOf("arenilla", "limo", "grava fina"), listOf("roca", "barro", "peñasco")),
        "DIAL" to OfflineTranslationEntry("dial / marcar", "Esfera circular con números o indicadores, o seleccionar un ajuste.", listOf("esfera", "indicador", "sintonizar"), listOf("desconectar", "en blanco")),

        // Level 6
        "EARTH" to OfflineTranslationEntry("tierra / planeta", "El planeta en que vivimos, o el suelo fértil donde crecen las plantas.", listOf("mundo", "suelo", "terreno"), listOf("cielo", "firmamento", "aire")),
        "HEAT" to OfflineTranslationEntry("calor", "Cualidad de estar caliente o temperatura elevada; calidez.", listOf("calidez", "ardor", "fervor"), listOf("frío", "helada", "escarcha")),
        "BREATH" to OfflineTranslationEntry("aliento / brisa", "El aire que entra y sale de los pulmones, o un suave soplo de viento.", listOf("inhalación", "brisa", "respiración"), listOf("asfixia", "quietud")),
        "BEAR" to OfflineTranslationEntry("soportar / oso", "Llevar, apoyar o resistir algo difícil; también un gran mamífero del bosque.", listOf("soportar", "cargar", "tolerar"), listOf("soltar", "evitar", "abandonar")),
        "HEART" to OfflineTranslationEntry("corazón / núcleo", "La parte central de algo, o el órgano símbolo de emoción y valor.", listOf("núcleo", "centro", "espíritu"), listOf("borde", "exterior", "apatía")),
        "RATE" to OfflineTranslationEntry("ritmo / calificar", "Medida de velocidad, frecuencia o valor; evaluar la calidad.", listOf("ritmo", "proporción", "evaluar"), listOf("adivinar", "ignorar")),

        // Level 7
        "DRAW" to OfflineTranslationEntry("dibujar / atraer", "Crear una imagen con líneas, o tirar suavemente de algo hacia uno.", listOf("trazar", "atraer", "tirar"), listOf("borrar", "repeler", "empujar")),
        "DAWN" to OfflineTranslationEntry("amanecer / alba", "La primera luz del día por la mañana, o el inicio de una nueva etapa.", listOf("alba", "amanecer", "comienzo"), listOf("anochecer", "ocaso", "crepúsculo")),
        "WANDER" to OfflineTranslationEntry("deambular / vagar", "Caminar o viajar sin prisa ni destino fijo, explorando libremente.", listOf("recorrer", "pasear", "merodear"), listOf("apresurarse", "quedarse", "establecerse")),
        "WAND" to OfflineTranslationEntry("varita", "Vara fina o rama delgada asociada a la magia o a dirigir música.", listOf("vara", "batuta", "báculo"), listOf("garrote", "bloque")),
        "DRAWN" to OfflineTranslationEntry("dibujado / demacrado", "Corrido al tirar, trazado, o de aspecto cansado y pálido por el esfuerzo.", listOf("trazado", "corrido", "demacrado"), listOf("renovado", "radiante", "empujado")),
        "WARN" to OfflineTranslationEntry("advertir", "Alertar a alguien de antemano sobre un posible peligro o problema.", listOf("avisar", "alertar", "prevenir"), listOf("engañar", "tranquilizar", "ignorar")),

        // Level 8
        "STEAM" to OfflineTranslationEntry("vapor", "La neblina caliente que se forma cuando hierve el agua.", listOf("vapor", "vaho", "niebla"), listOf("hielo", "escarcha", "sólido")),
        "STAR" to OfflineTranslationEntry("estrella", "Astro luminoso que brilla en el cielo nocturno, o figura destacada.", listOf("astro", "luminaria", "faro"), listOf("sombra", "desconocido")),
        "STREAM" to OfflineTranslationEntry("arroyo / corriente", "Pequeño río estrecho de agua clara, o flujo continuo.", listOf("riachuelo", "arroyo", "corriente"), listOf("sequía", "estancamiento")),
        "SMART" to OfflineTranslationEntry("inteligente / elegante", "Rápido de mente y astuto, o pulcro y elegante en su aspecto.", listOf("listo", "agudo", "astuto"), listOf("torpe", "descuidado", "necio")),
        "MATE" to OfflineTranslationEntry("compañero", "Amigo cercano o socio que comparte un viaje o una tarea.", listOf("compañero", "socio", "aliado"), listOf("rival", "extraño", "enemigo")),
        "TEAM" to OfflineTranslationEntry("equipo", "Grupo de personas que colaboran juntas hacia una meta común.", listOf("tripulación", "escuadra", "alianza"), listOf("solitario", "oponente", "individuo")),

        // Level 9
        "SOFT" to OfflineTranslationEntry("suave / blando", "Agradable al tacto, bajo en volumen o dulce y calmado en el tono.", listOf("gentil", "tierno", "apacible"), listOf("áspero", "rígido", "ruidoso")),
        "FOSTER" to OfflineTranslationEntry("fomentar / cultivar", "Impulsar el crecimiento, desarrollo o bienestar de una idea o vínculo.", listOf("nutrir", "cultivar", "promover"), listOf("obstaculizar", "descuidar", "sofocar")),
        "FOREST" to OfflineTranslationEntry("bosque", "Extensa área densamente poblada de árboles altos y vida silvestre.", listOf("arboleda", "selva", "bosquecillo"), listOf("llanura", "pradera", "desierto")),
        "FROST" to OfflineTranslationEntry("escarcha", "Capa blanca y fina de cristales de hielo formada en superficies frías.", listOf("helada", "cencellada", "frío"), listOf("deshielo", "calor", "tibieza")),
        "REST" to OfflineTranslationEntry("descanso / resto", "Período de relajación serena, o la parte restante de algo.", listOf("reposo", "calma", "resto"), listOf("fatiga", "esfuerzo", "agitación")),
        "ROSE" to OfflineTranslationEntry("rosa / se elevó", "Arbusto floral aromático célebre en poesía; también pasado de elevarse.", listOf("flor", "ascendió", "subió"), listOf("cayó", "se hundió", "espina")),

        // Level 10
        "LEND" to OfflineTranslationEntry("prestar / aportar", "Entregar algo temporalmente esperando recuperarlo, o aportar una cualidad.", listOf("prestar", "otorgar", "brindar"), listOf("pedir prestado", "retener", "tomar")),
        "DONE" to OfflineTranslationEntry("hecho / terminado", "Completado, finalizado o preparado por completo.", listOf("terminado", "logrado", "completo"), listOf("inacabado", "incompleto", "pendiente")),
        "GOLDEN" to OfflineTranslationEntry("dorado / áureo", "Resplandeciente con tono amarillo cálido como el oro, o excepcional.", listOf("ámbar", "radiante", "precioso"), listOf("opaco", "sombrío", "deslustrado")),
        "GLEN" to OfflineTranslationEntry("cañada / valle estrecho", "Un valle montañoso estrecho, tranquilo y apartado, a menudo con arroyo.", listOf("valle", "hondonada", "cañada"), listOf("cumbre", "pico", "cresta")),
        "LODGE" to OfflineTranslationEntry("cabaña / alojarse", "Pequeña casa rústica en la naturaleza, o quedar firmemente encajado.", listOf("cabaña", "refugio", "asentarse"), listOf("desalojar", "partir", "expulsar")),
        "GOLD" to OfflineTranslationEntry("oro", "Metal precioso de color amarillo cálido valorado por su brillo y rareza.", listOf("oro", "tesoro", "ámbar"), listOf("escoria", "hierro", "plomo")),

        // Level 11
        "SHARE" to OfflineTranslationEntry("compartir / parte", "Dividir y usar algo en conjunto con otros, o expresar sentimientos.", listOf("dividir", "contribuir", "porción"), listOf("acaparar", "guardar", "retener")),
        "SHAVE" to OfflineTranslationEntry("afeitar / rebajar", "Cortar el vello al ras de la piel, o rebanar una capa muy fina.", listOf("recortar", "pelar", "rasurar"), listOf("crecer", "engrosar", "añadir")),
        "STARVE" to OfflineTranslationEntry("morir de hambre", "Sufrir gravemente por falta de alimento, o privar de recursos esenciales.", listOf("pasar hambre", "privar", "hambrear"), listOf("banquetear", "nutrir", "saciar")),
        "HARVEST" to OfflineTranslationEntry("cosecha / recolectar", "Estación y proceso de recoger cultivos maduros, o fruto de un largo esfuerzo.", listOf("cosecha", "segar", "recolectar"), listOf("sembrar", "plantar", "desperdiciar")),
        "HASTE" to OfflineTranslationEntry("prisa / precipitación", "Rapidez excesiva o urgencia que a menudo provoca descuidos.", listOf("urgencia", "apuro", "rapidez"), listOf("paciencia", "demora", "calma")),

        // Level 12
        "GRIME" to OfflineTranslationEntry("mugre / hollín", "Suciedad persistente u hollín incrustado profundamente en una superficie.", listOf("hollín", "suciedad", "mancha"), listOf("limpieza", "brillo", "pulcritud")),
        "IMAGE" to OfflineTranslationEntry("imagen", "Representación visual, cuadro mental o impresión general del público.", listOf("semejanza", "retrato", "visión"), listOf("realidad", "abstracción")),
        "MIGRATE" to OfflineTranslationEntry("migrar", "Desplazarse estacionalmente de una región a otra buscando mejor clima o alimento.", listOf("trasladarse", "viajar", "emigrar"), listOf("establecerse", "permanecer", "quedarse")),
        "MERIT" to OfflineTranslationEntry("mérito / merecer", "Cualidad de ser especialmente digno de elogio, valor o recompensa.", listOf("valor", "virtud", "excelencia"), listOf("defecto", "demérito", "falla")),
        "TIMER" to OfflineTranslationEntry("temporizador", "Dispositivo que mide intervalos transcurridos o avisa al terminar un plazo.", listOf("cronómetro", "reloj", "contador"), listOf("atemporalidad")),
        "TIGER" to OfflineTranslationEntry("tigre", "Poderoso felino salvaje a rayas originario de los bosques de Asia.", listOf("felino", "gran gato", "depredador"), listOf("presa", "cordero")),

        // Level 13
        "CAGE" to OfflineTranslationEntry("jaula", "Estructura de barrotes o alambres usada para encerrar aves o animales.", listOf("recinto", "corral", "jaula"), listOf("libertad", "cielo abierto", "naturaleza")),
        "CLEAR" to OfflineTranslationEntry("claro / despejado", "Fácil de entender o transparente; completamente libre de nubes o dudas.", listOf("lúcido", "transparente", "nítido"), listOf("turbio", "vago", "oscuro")),
        "GLACIER" to OfflineTranslationEntry("glaciar", "Enorme río de hielo denso que avanza lentamente formado por nieve compacta.", listOf("campo de hielo", "masa glaciar", "témpano"), listOf("lava", "desierto", "oasis")),
        "GLARE" to OfflineTranslationEntry("resplandor / mirada fija", "Luz fuerte y deslumbrante, o mirada intensa y severa.", listOf("fulgor", "deslumbramiento", "ceño"), listOf("brillo suave", "sombra", "sonrisa")),
        "RELIC" to OfflineTranslationEntry("reliquia", "Objeto, costumbre o monumento que sobrevive de una época antigua.", listOf("artefacto", "herencia", "vestigio"), listOf("novedad", "modernidad", "innovación")),
        "GRACE" to OfflineTranslationEntry("gracia / elegancia", "Elegancia fluida y natural en el movimiento, o amabilidad cortés.", listOf("elegancia", "porte", "finura"), listOf("torpeza", "desgarbo", "rudeza")),

        // Level 14
        "VERSE" to OfflineTranslationEntry("verso / estrofa", "Escritura dispuesta con ritmo métrico, o una estrofa de poesía.", listOf("estrofa", "poesía", "lírica"), listOf("prosa", "ensayo")),
        "SERVE" to OfflineTranslationEntry("servir", "Cumplir deberes para otros, ofrecer comida o desempeñar una función útil.", listOf("asistir", "entregar", "cumplir"), listOf("descuidar", "estorbar", "desobedecer")),
        "RESOLVE" to OfflineTranslationEntry("resolver / determinación", "Hallar una solución firme a un problema, o firme determinación de propósito.", listOf("decidir", "zanjar", "entereza"), listOf("dudar", "vacilar", "indecisión")),
        "REVEL" to OfflineTranslationEntry("deleitarse / celebrar", "Disfrutar con entusiasmo desbordante y alegría de una experiencia.", listOf("gozar", "saborear", "celebrar"), listOf("lamentar", "llorar", "despreciar")),
        "SOLVE" to OfflineTranslationEntry("resolver / descifrar", "Encontrar la respuesta o explicación correcta a un misterio o reto.", listOf("descifrar", "desentrañar", "aclarar"), listOf("complicar", "confundir", "desconcertar")),
        "EVER" to OfflineTranslationEntry("siempre / alguna vez", "En cualquier momento, o de manera continua y eterna sin fin.", listOf("siempre", "por siempre", "constantemente"), listOf("nunca", "rara vez")),

        // Level 15
        "LYRIC" to OfflineTranslationEntry("lírico / letra", "Que expresa profunda emoción personal con lenguaje poético y musical.", listOf("poético", "melódico", "verso"), listOf("prosaico", "plano", "seco")),
        "CITY" to OfflineTranslationEntry("ciudad", "Gran centro urbano densamente poblado de cultura y comercio.", listOf("metrópoli", "urbe", "municipio"), listOf("pueblo", "aldea", "naturaleza")),
        "CLARITY" to OfflineTranslationEntry("claridad / lucidez", "Cualidad de ser coherente, luminoso e inconfundiblemente claro.", listOf("lucidez", "precisión", "pureza"), listOf("ambigüedad", "confusión", "bruma")),
        "CLAY" to OfflineTranslationEntry("arcilla / barro", "Tierra natural fina que es moldeable húmeda y dura al hornearse.", listOf("terracota", "barro", "cerámica"), listOf("acero", "piedra", "arena")),
        "AIRY" to OfflineTranslationEntry("aireado / ligero", "Espacioso, luminoso y bien ventilado, o delicado y grácil.", listOf("fresco", "ligero", "etéreo"), listOf("cargado", "pesado", "estrecho")),
        "TRAIL" to OfflineTranslationEntry("sendero / rastro", "Camino sinuoso en la naturaleza, o huellas dejadas al avanzar.", listOf("senda", "pista", "ruta"), listOf("delantera", "autopista")),
        "TRIAL" to OfflineTranslationEntry("prueba / juicio", "Evaluación formal de resistencia, desempeño o verdad antes de juzgar.", listOf("prueba", "examen", "experimento"), listOf("certeza", "facilidad", "evidencia")),

        // Level 16
        "VIPER" to OfflineTranslationEntry("víbora", "Serpiente venenosa de montaña, o metafóricamente una persona traicionera.", listOf("serpiente", "áspid", "culebra"), listOf("aliado", "protector")),
        "RIVAL" to OfflineTranslationEntry("rival / competir", "Persona o grupo que compite por el mismo objetivo, o igualar en excelencia.", listOf("competidor", "contendiente", "adversario"), listOf("socio", "aliado", "partidario")),
        "PREVAIL" to OfflineTranslationEntry("prevalecer / triunfar", "Demostrarse más fuerte y vencer la oposición, o mantenerse vigente.", listOf("triunfar", "superar", "perdurar"), listOf("ceder", "rendirse", "fracasar")),
        "PLEA" to OfflineTranslationEntry("súplica / alegato", "Llamado urgente y sincero, o solicitud formal de ayuda o clemencia.", listOf("ruego", "súplica", "petición"), listOf("exigencia", "negativa", "orden")),
        "VEIL" to OfflineTranslationEntry("velo / velar", "Cubierta fina y translúcida, u ocultar parcialmente algo en niebla o misterio.", listOf("manto", "cortina", "velo"), listOf("revelar", "exponer", "desvelar"))
    )
}
