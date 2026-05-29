package com.example.data

enum class QuestionType {
    STRUCTURE, WRITTEN_EXPRESSION
}

data class Question(
    val id: Int,
    val text: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctOption: String, // "A", "B", "C", "D"
    val rationale: String,
    val type: QuestionType,
    val scoreWeight: Int = 100
)

data class ToeflTip(
    val title: String,
    val detail: String
)

data class ToeflModule(
    val id: Int,
    val title: String,
    val description: String,
    val subtopics: List<String>,
    val explanationText: String, // Markdowns of concepts
    val tips: List<ToeflTip>,
    val questions: List<Question>
)

object ToeflContent {
    private val baseModules = listOf(
        ToeflModule(
            id = 1,
            title = "MODUL 1: SENTENCE STRUCTURE",
            description = "Memahami struktur dasar kalimat bahasa Inggris akademis (Klausa Tunggal, Appositive, dan Kalimat Majemuk).",
            subtopics = listOf(
                "Elemen Klausa Utama (Subject + Verb)",
                "Jebakan Appositive",
                "Aturan Jumlah Connector Klausa"
            ),
            explanationText = """
                Sentence Structure adalah pondasi terpenting dalam TOEFL ITP Section 2 (Structure and Written Expression). Di sini, Anda diuji untuk mengenali apakah sebuah kalimat sudah utuh secara tata bahasa (has a complete thought with proper grammar structure).
                
                Setiap kalimat mandiri (independent clause) dalam bahasa Inggris minimal harus memiliki **satu Subject (Subjek)** dan **satu Verb (Kata Kerja Utama)**.
                
                ### 1. Elemen Dasar: Subject + Verb
                Banyak kegagalan terjadi hanya karena peserta tidak memeriksa apakah kalimat sudah memiliki subjek dan kata kerja utama. 
                - **Subject** berupa Noun (kata benda), Pronoun (kata ganti), Noun Phrase, Gerund, atau Noun Clause.
                - **Verb** harus berupa *finite verb* (kata kerja ber-tense), bukan sekadar *non-finite* seperti bare present participle (V-ing tanpa be) atau infinitive (to + V1).
                
                ### 2. Jebakan Appositive
                Appositive adalah kata benda atau frasa kata benda yang menjelaskan kata benda lain di dekatnya. Appositive sering dikelilingi oleh koma.
                - Pola 1: [Subject], [Appositive], [Verb]. Contoh: "Sarah, a brilliant biochemist, won the award."
                - Pola 2: [Appositive], [Subject] [Verb]. Contoh: "A brilliant biochemist, Sarah won the award."
                *Jebakan:* Peserta sering salah mengira kata benda di dalam appositive sebagai subjek kalimat, sehingga mereka memilih verb tambahan atau melewatkan subjek asli.
                
                ### 3. Aturan Konektor Klausa (Clause Connectors)
                Apabila kalimat memiliki lebih dari satu subjek dan satu verb, maka itu adalah kalimat majemuk (compound/complex sentence) yang membutuhkan penghubung (connector).
                - Rumus Emas: **Jumlah Klausa - 1 = Jumlah Konektor**
                - Jika ada **2 klausa** (2 Subject, 2 Verb), Anda wajib memiliki **1 konektor**.
                - Jika ada **3 klausa** (3 Subject, 3 Verb), Anda wajib memiliki **2 konektor**.
                - Macam-macam konektor meliputi coordinating conjunctions (and, but, or, so, yet) dan subordinating conjunctions (although, because, while, when, if, dll.).
            """.trimIndent(),
            tips = listOf(
                ToeflTip(
                    title = "Trik 1: Identifikasi Subjek dan Verb Terlebih Dahulu",
                    detail = "Saat membaca soal Structure, coret secara mental mana yang merupakan Subjek dan mana Verb-nya. Jika kalimat sudah lengkap S+V dan tidak ada konektor, jangan pilih opsi yang mengandung kata kerja utama tambahan atau subjek tambahan!"
                ),
                ToeflTip(
                    title = "Trik 2: Deteksi Appositive dengan Koma Ganda",
                    detail = "Bila Anda melihat susunan kata yang diapit dua koma tepat setelah titik-titik subjek (misal: '______, a famous writer, wrote...'), abaikan frasa di antara koma tersebut untuk mengetahui subjek aslinya. Kosong itu pasti menyasar subjek utama."
                ),
                ToeflTip(
                    title = "Trik 3: Hitung Jumlah Kata Kerja untuk Menentukan Konektor",
                    detail = "Jika sebuah kalimat memiliki dua kata kerja yang dipisahkan namun tidak ada konektor, carilah pilihan jawaban yang menyediakan konektor (dan terkadang subjek tambahan) agar kalimat tersebut seimbang sesuai rumus 'Jumlah Klausa - 1 = Konektor'."
                )
            ),
            questions = listOf(
                Question(
                    id = 101,
                    text = "During the late nineteenth century, ______ of land in the United States was devoted to agriculture than to any other activity.",
                    optionA = "more acreage",
                    optionB = "a larger acreage",
                    optionC = "more acreage was",
                    optionD = "larger acreage",
                    correctOption = "A",
                    rationale = "Kalimat di atas sudah memiliki kata kerja utama 'was devoted'. Oleh karena itu, kita tidak memerlukan kata kerja tambahan lagi seperti 'was' pada pilihan (C). Frasa pembanding menggunakan kata 'than', sehingga membutuhkan kata 'more' di awal kalimat untuk melengkapi subjek 'more acreage of land' (lebih banyak cakupan wilayah tanah).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 102,
                    text = "________, a teammate of the legendary baseball player Babe Ruth, set many records during his career.",
                    optionA = "Lou Gehrig was",
                    optionB = "Lou Gehrig",
                    optionC = "Lou Gehrig who",
                    optionD = "Lou Gehrig, because",
                    correctOption = "B",
                    rationale = "Kalimat ini mengandung appositive yaitu ', a teammate of the legendary baseball player Babe Ruth,'. Jika kita abaikan appositive tersebut, kalimat menjadi '________ set many records...'. Kata kerja utamanya adalah 'set'. Kalimat ini belum memiliki Subjek utama. Jadi, pilihlah subjek murni tanpa kata kerja pembantu (seperti 'was' pada A) atau konektor (seperti 'who' pada C / 'because' pada D). Jawaban terbaik adalah Lou Gehrig (B).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 103,
                    text = "The highly polished stones known as gems are usually minerals, _________ some organic substances, such as amber and jet, are also used.",
                    optionA = "but",
                    optionB = "because of",
                    optionC = "and although",
                    optionD = "despite",
                    correctOption = "A",
                    rationale = "Kalimat ini terdiri dari dua klausa mandiri yang utuh: (1) 'The highly polished stones... are usually minerals' dan (2) 'some organic substances... are also used'. Terdapat tanda koma sebelum titik-titik dan klausa kedua menunjukkan pertentangan (kontras). Kata hubung koordinatif (coordinate conjunction) 'but' (A) adalah pilihan paling tepat untuk menggabungkan dua klausa ini. Pilihan (B) dan (D) adalah preposisi (memerlukan noun phrase, bukan klausa), sedangkan (C) membuat kalimat kehilangan logika hubungan.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 104,
                    text = "For many years, the museum _________ by a board of trustees comprising both local business leaders and prominent artists.",
                    optionA = "governing",
                    optionB = "has been governed",
                    optionC = "is governing",
                    optionD = "which has governed",
                    correctOption = "B",
                    rationale = "Kalimat ini membutuhkan kata kerja utama (finite verb) yang pasif karena terdapat pelaku berupa agen 'by a board of trustees...'. Pilihan (A) 'governing' bukan kata kerja finite yang bisa berdiri sendiri tanpa to-be. Pilihan (D) mengandung kata hubung adjectival 'which' yang membuat klausa menjadi dependen, menyisakan kalimat tanpa kata kerja utama. Pilihan (C) bermakna aktif ('sedang menguasai/memerintah'). Jawaban tepat pasif adalah 'has been governed' (B) (telah diatur/dipimpin).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 105,
                    text = "According to astronomical calculations, the gravitational pull of the moon _________ tides at regular intervals on Earth.",
                    optionA = "created that",
                    optionB = "is created",
                    optionC = "creates",
                    optionD = "which creates",
                    correctOption = "C",
                    rationale = "Subjek kalimat adalah 'the gravitational pull of the moon' (gaya tarik gravitasi bulan) yang merupakan benda tunggal. Kalimat ini belum memiliki kata kerja utama (verb). Kalimat membutuhkan kata kerja aktif sederhana berbentuk tunggal (singular active verb) yaitu 'creates' (C) (menciptakan pasang surut). Pilihan (A) dan (D) menyisipkan kata hubung ('that', 'which') yang merusak kelengkapan klausa utama. Pilihan (B) adalah kalimat pasif yang tidak masuk akal secara makna ('gaya tarik bulan diciptakan pasang surut').",
                    type = QuestionType.STRUCTURE
                )
            )
        ),
        ToeflModule(
            id = 2,
            title = "MODUL 2: VERB FORM AND TENSES",
            description = "Memahami kesesuaian kata kerja (Subject-Verb Agreement), penggunaan tenses berdasarkan penanda waktu, kalimat pasif, dan subjunctive.",
            subtopics = listOf(
                "Sinyal Waktu & Tenses Umum",
                "Past Perfect vs Simple Past",
                "Pola Passive Voice (Kalimat Pasif)",
                "Klausa Subjungtif (Subjunctive Clause)"
            ),
            explanationText = """
                Masalah kata kerja (verbs) adalah salah satu ranah kesalahan yang paling sering diuji di TOEFL ITP, khususnya pada bagian Written Expression. Penggunaan kata kerja harus tepat secara waktu (tense) dan struktur makna (aktif/pasif).
                
                ### 1. Sinyal Waktu & Tenses Umum
                - **Present Perfect**: Menunjukkan aksi dari masa lampau yang masih terasa atau berlanjut sekarang. Ditandai oleh kata **since** (misal: since 2015) atau **for** (for two decades). Rumus: `Subject + has/have + Verb 3`.
                - **Simple Past**: Menunjukkan aksi spesifik yang selesai di masa lampau. Ditandai oleh: **yesterday, ...ago, in [tahun masa lalu, misal: in 1980], last...**. Rumus: `Subject + Verb 2`.
                
                ### 2. Past Perfect vs Simple Past
                Ketika ada dua kejadian terjadi di masa lampau, kejadian yang terjadi **lebih dahulu** diungkapkan dengan **Past Perfect** (`had + Verb 3`), sedangkan kejadian berikutnya diungkapkan dengan **Simple Past** (`Verb 2`). 
                - Sering dihubungkan oleh konektor seperti *before, after, by the time*.
                - Contoh: "By the time he arrived (V2), the train had left (had + V3)."
                
                ### 3. Kalimat Pasif (Passive Voice)
                Diuji untuk melihat kepekaan peserta apakah subjek melakukan tindakan (aktif) atau dikenakan tindakan (pasif).
                - Rumus Pasif: **be + Verb 3** (is, am, are, was, were, be, been, being + V3).
                - Petunjuk: Seringkali diikuti preposisi **by** untuk menunjukkan agen pelaku.
                
                ### 4. Klausa Subjungtif (Subjunctive Clause)
                Subjunctive digunakan setelah kata kerja saran, desakan, atau perintah penting seperti: **insist, suggest, recommend, demand, propose, request, require** diikuti oleh kata **that**.
                - Aturan Emas: Kata kerja di dalam anak kalimat *that-clause* setelah kata kerja di acima **HARUS menggunakan bentuk dasar (base form / Verb 1)** tanpa akhiran s/es, tanpa ed, tanpa ing, bahkan tanpa to-infinitive, terlepas dari apakah subjeknya tunggal atau jamak.
                - Contoh: "The guide insisted that he *take* (bukan takes/took) a map."
                - Jika pasif gunakan **be + V3**: "They required that the rule *be updated* (bukan is updated)."
            """.trimIndent(),
            tips = listOf(
                ToeflTip(
                    title = "Trik 1: Waspadai Prepositional Phrase pada Subject-Verb Agreement",
                    detail = "Seringkali subjek dan kata kerja dipisahkan oleh kata depan (of, of the..., in, with). Jangan tertipu oleh kata benda jamak di dekat kata kerja. Selalu cari subjek asli sebelum preposisi pertama! Misal: 'A directory (singular) of companies is (bukan are)...'"
                ),
                ToeflTip(
                    title = "Trik 2: Deteksi Hubungan Waktu 'Since' dan 'Present Perfect'",
                    detail = "Jika Anda melihat kata 'since' diikuti titik waktu (seperti 'since last year' atau 'since the war ended'), cari kata kerja utama berbentuk 'has/have + V3'. Ini adalah jebakan tenses yang sangat umum di bagian error analysis."
                ),
                ToeflTip(
                    title = "Trik 3: 'Be + Verb 3' adalah Kunci Kalimat Pasif",
                    detail = "Jika subjek kalimat berupa benda mati (seperti 'The report', 'The bridge'), tanyakan pada diri sendiri: apakah benda ini bisa bertindak? Jika tidak, ia harus dipasifkan. Pastikan struktur kata kerjanya memiliki kombinasi 'be' dan 'Verb 3'!"
                ),
                ToeflTip(
                    title = "Trik 4: Cari Kata Dasar Murni Setelah Kata Desakan (Subjunctive)",
                    detail = "Saat menemukan kata kerja 'insist', 'suggest', 'require', 'demand', 'recommend' + 'that', langsung cari kata kerja berikutnya. Jika ada penambahan s/es, to, past form, atau is/are/was/were murni, tandai itu sebagai kesalahan gramatikal!"
                )
            ),
            questions = listOf(
                Question(
                    id = 201,
                    text = "By the time the search party finally located the lost hikers, they _________ in the desert for nearly three days.",
                    optionA = "survived",
                    optionB = "had survived",
                    optionC = "have survived",
                    optionD = "were surviving",
                    correctOption = "B",
                    rationale = "Konektor penanda waktu 'By the time' yang diikuti oleh kejadian masa lampau ('located' berbentuk Verb 2) menunjukkan bahwa tindakan lain di anak kalimat tersebut sudah selesai terlebih dahulu sebelum kejadian lampau itu. Hal ini memerlukan tenses Past Perfect yaitu 'had + Verb 3'. Jawaban tepat adalah 'had survived' (B).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 202,
                    text = "The commission (A) insists that (B) every proposed regulation (C) is thoroughly evaluated before it is (D) enacted.",
                    optionA = "insists",
                    optionB = "every proposed",
                    optionC = "is",
                    optionD = "enacted",
                    correctOption = "C",
                    rationale = "Kalimat ini menggunakan kata kerja desakan murni 'insists' diikuti oleh 'that'. Di dalam klausa 'that every proposed regulation [verb]...', kata kerja yang digunakan harus mengikuti aturan Subjunctive (bentuk dasar). Karena kalimat ini pasif ('dievaluasi secara menyeluruh'), maka auxilliary 'is' tidak diperbolehkan dan harus diganti dengan bentuk aslinya (base form), yaitu 'be'. Jadi, pilihan (C) salah dan harus diganti dengan 'be'.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 203,
                    text = "Unlike many other metals, copper _________ easily into thin wires without losing its strength.",
                    optionA = "can be drawn",
                    optionB = "can draw",
                    optionC = "is drawing",
                    optionD = "drawn",
                    correctOption = "A",
                    rationale = "Tembaga ('copper') adalah benda mati yang ditarik/diregangkan menjadi kawat, yang berarti memerlukan makna pasif. Struktur pasif dari modal 'can' adalah 'can + be + Verb 3'. Kata 'drawn' adalah Verb 3 dari 'draw'. Oleh karena itu, 'can be drawn' (A) adalah pilihan pasif yang tepat. Pilihan B aktif, C aktif progresif, sedangkan D bukan kata kerja finite yang mandiri.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 204,
                    text = "Recent studies indicate that since 2010, the local population of bald eagles _________ by nearly forty percent.",
                    optionA = "is increasing",
                    optionB = "will increase",
                    optionC = "has increased",
                    optionD = "increased",
                    correctOption = "C",
                    rationale = "Kehadiran penanda waktu 'since 2010' mengindikasikan bahwa peristiwa tersebut dimulai di masa lalu dan masih berlangsung hingga saat ini. Ini adalah fungsi utama dari Present Perfect Tense. Karena subjeknya 'the local population' adalah kata benda tunggal (singular noun), maka dipasangkan dengan 'has + Verb 3' yaitu 'has increased' (C).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 205,
                    text = "A list of (A) successful candidates (B) were posted on the (C) departmental bulletin board (D) yesterday morning.",
                    optionA = "successful",
                    optionB = "were",
                    optionC = "departmental",
                    optionD = "yesterday morning",
                    correctOption = "B",
                    rationale = "Subjek dari kalimat ini adalah 'A list' (sebuah daftar) yang merupakan kata benda tunggal (singular noun). Frasa 'of successful candidates' hanyalah prepositional phrase penjelas yang tidak mengubah sifat singularitas dari subjek utama. Oleh karena itu, kata kerja jamak 'were' (B) adalah salah dan harus diganti menjadi kata kerja tunggal 'was' (menyesuaikan penanda waktu lampau 'yesterday morning').",
                    type = QuestionType.WRITTEN_EXPRESSION
                )
            )
        ),
        ToeflModule(
            id = 3,
            title = "MODUL 3: NOUN AND PRONOUNS",
            description = "Mempelajari perbedaan kata benda dapat dihitung (countable) dan tidak dapat dihitung (uncountable) serta kesesuaian kata ganti (Agreement).",
            subtopics = listOf(
                "Countable vs Uncountable Noun",
                "Singular vs Plural Noun Traps",
                "Pronoun-Noun Agreement"
            ),
            explanationText = """
                Kata benda (Noun) dan kata ganti (Pronoun) adalah elemen penting yang kerap kali disabotase dalam soal TOEFL ITP bagian Written Expression guna menguji pemahaman gramatikal kuantitas dan keselarasan pronoun.
                
                ### 1. Countable vs Uncountable Noun
                - **Countable Nouns** (Dapat Dihitung): Memiliki bentuk tunggal dan jamak. Diikuti oleh determine penanda jamak seperti: *many, few, several, a number of, those*.
                - **Uncountable Nouns** (Tidak Dapat Dihitung): Hanya memiliki satu bentuk (tunggal secara gramatikal). Tidak boleh berakhiran -s/es, tidak boleh menggunakan artikel a/an di depannya, dan harus dipasangkan dengan determiner penanda uncountable seperti: *much, little, massive amount of, less*.
                - *Uncountable Nouns Terpopuler di TOEFL:* **Information, equipment, advice, research, baggage, furniture, homework, paper, money, clothing, transportation, scenery**.
                
                ### 2. Singular vs Plural Noun Traps
                Waspadai kata benda jamak tidak beraturan (irregular plural nouns) yang tampak seperti kata tunggal atau sebaliknya:
                - Tunggal -> Jamak: *Criterion -> Criteria*, *Phenomenon -> Phenomena*, *Analysis -> Analyses*, *Hypothesis -> Hypotheses*, *Child -> Children*, *Tooth -> Teeth*.
                
                ### 3. Pronoun-Noun Agreement
                Pronoun (kata ganti) harus cocok dengan Noun (kata benda/antecedent) yang diwakilinya dalam hal jumlah (tunggal/jamak) dan jenis (orang/benda/gender).
                - Jika bendanya **tunggal** (singular): gunakan kata ganti seperti *it, its, itself, he, she, his, her*.
                - Jika bendanya **jamak** (plural): gunakan kata ganti seperti *they, them, their, theirs, themselves*.
                - **Jebakan:** TOEFL seringkali menyalahgunakan kata ganti penunjuk 'its' (miliknya - tunggal) dengan 'their' (milik mereka - jamak) secara terbalik, atau tertukar dengan 'it's' yang berarti singkatan 'it is'.
                - Subjek tunggal abstrak seperti **Neither, Either, Each, Everyone, Everybody, Nothing, None of the...** yang diikuti kata benda jamak tetap dianggap sebagai **subjek tunggal** dan harus menggunakan kata ganti tunggal.
            """.trimIndent(),
            tips = listOf(
                ToeflTip(
                    title = "Trik 1: Hafalkan Daftar Uncountable Nouns Utama",
                    detail = "Ketika Anda melihat kata 'equipments', 'informations', 'sceneries', atau 'furnitures' digarisbawahi dalam Written Expression, segera pilih kata tersebut! Mereka adalah uncountable nouns yang tidak boleh diubah menjadi jamak dengan akhiran -s."
                ),
                ToeflTip(
                    title = "Trik 2: Lacak Garis Referensi Pronoun",
                    detail = "Jika Anda melihat kata ganti seperti 'its' atau 'their' digarisbawahi, segera telusuri ke belakang kalimat: kata benda mana yang digantikannya? Jika kata benda aslinya bermakna tunggal, pastikan pronoun-nya 'its'. Jika jamak, pronoun-nya harus 'their'."
                ),
                ToeflTip(
                    title = "Trik 3: 'Each' dan 'Neither' Selalu Berbau Tunggal",
                    detail = "Meskipun didampingi oleh preposisi penjelas jamak (seperti 'Each of the candidates' atau 'Neither of the proposals'), kata benda aslinya tetaplah tunggal. Maka, pastikan kata ganti atau kata kerja penerusnya berbentuk tunggal!"
                )
            ),
            questions = listOf(
                Question(
                    id = 301,
                    text = "The university (A) purchased state-of-the-art (B) equipments for the new chemistry laboratory (C) earlier this (D) semester.",
                    optionA = "purchased",
                    optionB = "equipments",
                    optionC = "earlier",
                    optionD = "semester",
                    correctOption = "B",
                    rationale = "Kata 'equipment' tergolong ke dalam uncountable noun (kata benda tidak dapat dihitung). Dalam bahasa Inggris formal, uncountable noun tidak diijinkan memiliki bentuk jamak bersuffix '-s'. Maka dari itu, bentuk 'equipments' adalah salah dan harus ditulis 'equipment'.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 302,
                    text = "Although many people believe that bats are blind, ________ actually have excellent vision in low-light conditions.",
                    optionA = "its",
                    optionB = "it",
                    optionC = "they",
                    optionD = "theirs",
                    correctOption = "C",
                    rationale = "Rumpang ini membutuhkan kata ganti subjek (subject pronoun) sebelum verb utama 'actually have'. Kata benda yang diganti adalah 'bats' (jamak). Kata ganti subjek untuk benda jamak adalah 'they' (C). Pilihan (A) kepemilikan tunggal, (B) subjek tunggal, dan (D) possessive pronoun mandiri.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 303,
                    text = "Neither of (A) the designers submitted (B) their blueprints before the deadline, so the project (C) was delayed (D) by a week.",
                    optionA = "the",
                    optionB = "their",
                    optionC = "was",
                    optionD = "delayed",
                    correctOption = "B",
                    rationale = "Kata 'Neither' bertindak sebagai subjek tunggal (singular subject). Ketika digunakan sebagai acuan kepemilikan, kata ganti pemiliknya haruslah tunggal, bukan jamak seperti 'their'. Pilihan 'their' seharusnya digantikan oleh 'his' atau 'her' atau 'his or her' demi menjaga keselarasan (pronoun agreement). Markah B salah.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 304,
                    text = "The director was pleased with the extensive _________ compiled by the market analysis team.",
                    optionA = "researches",
                    optionB = "research",
                    optionC = "a research",
                    optionD = "many researches",
                    correctOption = "B",
                    rationale = "Kata 'research' bersifat non-countable/uncountable noun. Struktur yang menggunakan akhiran jamak seperti 'researches' pada (A) dan (D) adalah keliru secara gramatikal. Pilihan (C) juga keliru karena uncountable noun tidak boleh didului artikel singular 'a'. Maka, bentuk murni 'research' (B) adalah satu-satunya jawaban yang benar.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 305,
                    text = "It is essential (A) to protect wild animals and (B) their natural habitats, (C) which is vital for (D) its long-term survival.",
                    optionA = "to protect",
                    optionB = "their",
                    optionC = "which",
                    optionD = "its",
                    correctOption = "D",
                    rationale = "Kata ganti 'its' (D) digunakan di akhir kalimat untuk menggantikan ketahanan hidup jangka panjang (long-term survival) dari 'wild animals' (hewan liar). Karena antecedent-nya berbentuk jamak ('wild animals'), maka kata gantinya pun wajib berbentuk jamak, yaitu 'their'. Maka 'its' adalah bentuk yang salah.",
                    type = QuestionType.WRITTEN_EXPRESSION
                )
            )
        ),
        ToeflModule(
            id = 4,
            title = "MODUL 4: ADJECTIVE AND ADVERBS",
            description = "Aturan pendamping kata: Adjective menerangkan Noun tunggal, sedangkan Adverb menerangkan Kata Kerja (Verb), Sifat (Adjective), atau Adverb lain.",
            subtopics = listOf(
                "Konsep Dasar Modifikasi Kata",
                "Struktur Adverb berakhiran -ly",
                "Jebakan Linking Verb",
                "Role Reversal Trap"
            ),
            explanationText = """
                Adjective (kata sifat) dan Adverb (kata keterangan) memiliki peran modifikasi yang sangat tegas dalam bahasa Inggris. TOEFL ITP kerap kali menguji kepekaan Anda terhadap posisi dan fungsi kedua kelas kata ini dengan cara saling membalikkan posisinya (Role Reversal Trap).
                
                ### 1. Perbedaan Mendasar Fungsi
                - **Adjective**: Bertugas menjelaskan **Noun** (kata benda) atau **Pronoun** (kata ganti). Adjective biasanya diletakkan sebelum noun yang dimodifikasinya. Contoh: "A *sweet* melody".
                - **Adverb**: Bertugas menjelaskan **Verb** (kata kerja), **Adjective** (kata sifat), atau **Adverb lain**. Adverb biasanya berakhiran suffix **-ly** (meskipun ada beberapa pengecualian seperti: *fast, hard, late, well*). Contoh: "She sang *sweetly* (menerangkan kata kerja sang)".
                
                ### 2. Pola Penempatan Berantai (Berulang)
                Seorang peserta TOEFL harus sangat akrab dengan salah satu susunan frasa kata benda paling berulang di ujian, yakni:
                `Article + Adverb (-ly) + Adjective + Noun`
                - Contoh: "A *highly* (Adverb) *creative* (Adjective) *scientist* (Noun)".
                - Di sini, kata keterangan 'highly' menjelaskan kata sifat 'creative', dan kata sifat 'creative' menjelaskan kata benda 'scientist'. Jika struktur diganti menjadi "highly creatively scientist", itu adalah kesalahan mutlak!
                
                ### 3. Jebakan Linking Verb (Subject Complement)
                Biasanya, kata kerja dijelaskan oleh kata keterangan (adverb). Namun, ada sekelompok kata kerja khusus yang disebut **Linking Verbs** (kata kerja penghubung / kata kerja sensoris) yang **TIDAK BOLEH** dijelaskan oleh Adverb, melainkan harus menggunakan **Adjective**.
                - Yang termasuk Linking Verbs: **be (is/am/are/was/were), feel, sound, smell, taste, look, seem, appear, become, remain, grow**.
                - Contoh Benar: "The food smells *delicious* (Adjective)" (bukan *deliciously*).
                - Contoh Benar: "He looks *calm* (Adjective)" (bukan *calmly*).
            """.trimIndent(),
            tips = listOf(
                ToeflTip(
                    title = "Trik 1: Gunakan Aturan 'Noun vs Non-Noun'",
                    detail = "Bila sebuah kata bergaris bawah terletak sebelum kata benda murni, kata tersebut haruslah berupa Adjective (bukan Adverb yang berakhiran -ly). Sebaliknya, jika ia memodifikasi kata kerja atau kata sifat, ia haruslah berakhiran -ly (Adverb)."
                ),
                ToeflTip(
                    title = "Trik 2: Lacak Linking Verb di Dekat Sinyal Rasa",
                    detail = "Saat membaca kalimat, waspadalah terhadap kata kerja 'feel, seem, look, remain, become'. Jika kata setelahnya digarisbawahi dan berbentuk adverb berakhiran -ly, hampir dipastikan itu adalah jawaban yang salah! Ubah Adverb tersebut menjadi Adjective pembangun."
                ),
                ToeflTip(
                    title = "Trik 3: Struktur '--ly + Adj + Noun' Selalu Harmonik",
                    detail = "Jika Anda menemukan susunan berurutan dua kata penjelas sebelum Noun, pastikan kata pertama adalah Adverb ber-ly dan kata kedua adalah Adjective murni. Periksa apakah salah satunya bertukar kelas kata secara mencurigakan di lembar Written Expression."
                )
            ),
            questions = listOf(
                Question(
                    id = 401,
                    text = "The newly (A) appointed manager spoke (B) eloquent at the press conference, (C) impressing both shareholders (D) and journalists.",
                    optionA = "appointed",
                    optionB = "eloquent",
                    optionC = "impressing",
                    optionD = "and",
                    correctOption = "B",
                    rationale = "Kata rumpang 'eloquent' (B) merupakan kata sifat (adjective) yang letaknya berada setelah kata kerja aksi 'spoke' (berbicara). Untuk memodifikasi atau menerangkan cara dari suatu kata kerja tindakan, kita wajib menggunakan kata keterangan (adverb) yang dibentuk dengan akhiran '-ly' yaitu 'eloquently'. Oleh karena itu, kata 'eloquent' salah secara gramatikal.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 402,
                    text = "The solar panels installed on the roof of the library are _________ enough to generate power during cloudy days.",
                    optionA = "efficient highly",
                    optionB = "highly efficient",
                    optionC = "high efficiency",
                    optionD = "highly efficiently",
                    correctOption = "B",
                    rationale = "Setelah linking verb 'are', kita membutuhkan kata sifat (adjective) untuk menerangkan subjek panels, yaitu 'efficient'. Kata sifat tersebut harus diterangkan lagi oleh kata keterangan intensitas (adverb) di depannya. Urutan yang benar adalah `adverb + adjective`, yaitu 'highly efficient' (B). Pilihan A terbalik, C adalah noun phrase, dan D adalah adverb berpasangan dengan adverb.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 403,
                    text = "The company (A) reported an (B) extremely (C) profitably quarter due to its innovative marketing (D) strategies.",
                    optionA = "reported",
                    optionB = "extremely",
                    optionC = "profitably",
                    optionD = "strategies",
                    correctOption = "C",
                    rationale = "Kata 'quarter' di sini berfungsi sebagai kata benda (noun) yang merujuk pada masa kuartal keuangan. Kata benda ini diterangkan langsung oleh kata penjelas sebelum dirinya. Oleh karena itu, kita membutuhkan kata sifat (adjective) yaitu 'profitable', bukan kata keterangan 'profitably'. Kata 'extremely' (adverb) sudah tepat bertugas menerangkan kata sifat profitable tersebut. Markah C salah.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 404,
                    text = "Although she felt _________ about the performance, she remained optimistic about the final competition.",
                    optionA = "disappointingly",
                    optionB = "disappointed",
                    optionC = "disappointment",
                    optionD = "disappointed of",
                    correctOption = "B",
                    rationale = "Kata 'felt' (merupakan bentuk lampau dari feel) tergolong sebagai Linking Verb. Setelah unsur linking verb, kata pelengkap wajib berwujud kata sifat (adjective sebagai subject complement). Kata sifat yang tepat untuk menerangkan perasaan kecewa seseorang adalah 'disappointed' (B). Pilihan A berbentuk adverb, C adalah kata benda, sedangkan D bermasalah dengan preposisi.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 405,
                    text = "The local government is (A) actively seeking a (B) satisfactory (C) resolved to the ongoing property tax (D) dispute.",
                    optionA = "actively",
                    optionB = "satisfactory",
                    optionC = "resolved",
                    optionD = "dispute",
                    correctOption = "C",
                    rationale = "Artikel 'a' dipadukan dengan kata sifat 'satisfactory' (memuaskan) menandakan kehadiran sebuah frasa kata benda yang berujung pada kata benda utama (noun). Kata 'resolved' adalah kata kerja (past participle/V3) yang keliru diposisikan di sini. Kata tersebut harus diganti dengan bentuk kata bendanya yaitu 'resolution' (resolusi). Jadi, (C) adalah jawaban yang salah.",
                    type = QuestionType.WRITTEN_EXPRESSION
                )
            )
        ),
        ToeflModule(
            id = 5,
            title = "MODUL 5: PREPOSITION AND CONJUNCTION",
            description = "Membedakan penggunaan preposisi dan konjungsi berdasarkan pengikutnya, serta menjaga struktur paralel pada kata hubung berpasangan.",
            subtopics = listOf(
                "Kata Depan (Preposition) vs Kata Hubung (Conjunction)",
                "Because vs Because of & Although vs In spite of",
                "Parallel Structure dengan Correlative Conjunctions"
            ),
            explanationText = """
                Kata depan (Preposition) dan kata hubung (Conjunction) memiliki tugas gramatikal yang sangat kontras di ranah penyusunan klausa, namun seringkali disamarkan penggunaannya karena memiliki arti atau makna semantik yang mirip.
                
                ### 1. Aturan Mutlak Pengikut (Preposition vs Conjunction)
                - **Conjunction** (Konjungsi klausa) bertugas menghubungkan dua buah klausa. Konjungsi **HARUS** selalu diikuti oleh susunan kalimat bermakna murni: `Subject + Verb`.
                  *Contoh:* **because, although, even though, since, while, unless**.
                - **Preposition** (Preposisi) bertugas menggabungkan kata atau frasa penjelas. Preposisi **HANYA BOLEH** diikuti oleh kata benda atau frasa kata benda (`Noun / Noun Phrase / Gerund`) dan tidak boleh diikuti kata kerja utama (finite verb).
                  *Contoh:* **because of, due to, in spite of, despite, during, instead of**.
                
                ### 2. Pasangan Kontras Terpopuler
                - **Because** (Conjunction) vs **Because of** / **Due to** (Preposition)
                  * "They stayed inside **because** *the weather was cold* (S + V)."
                  * "They stayed inside **because of** *the cold weather* (Noun Phrase)."
                - **Although** / **Even though** (Conjunction) vs **In spite of** / **Despite** (Preposition)
                  * "He won **although** *he had an injury* (S + V)."
                  * "He won **despite** / **in spite of** *his injury* (Noun Phrase)."
                  * *Catatan Penting:* Jangan pernah menulis "despite of"! Kata "despite" berdiri sendiri tanpa preposisi, sedangkan "in spite" wajib berpasangan dengan "of".
                
                ### 3. Parallel Structure (Struktur Sejajar & Berpasangan)
                Dalam bahasa Inggris, kata gabung koordinatif (and, but, or) atau kata hubung berpasangan (**Correlative Conjunctions**) mewajibkan unsur-unsur di sebelah kanan dan kirinya memiliki kelas kata atau struktur tata bahasa yang sejajar (Parallel Structure).
                - Pasangan tidak boleh tertukar:
                  * **both** berpasangan dengan **and**
                  * **either** berpasangan dengan **or**
                  * **neither** berpasangan dengan **nor**
                  * **not only** berpasangan dengan **but also**
                - Aturan Paralel: Jika setelah pasangan pertama berupa kata sifat (adjective), maka setelah pasangan kedua juga wajib berupa kata sifat. Jika setelah pasangan pertama berbentuk gerund (V-ing), maka setelah pasangan kedua pun wajib gerund.
            """.trimIndent(),
            tips = listOf(
                ToeflTip(
                    title = "Trik 1: Deteksi Verb Utama Setelah Kata Hubung Kontras/Sebab",
                    detail = "Bila menjumpai kata 'because of' atau 'in spite of' digarisbawahi, telusuri kata-kata berikutnya hingga mencapai koma. Jika Anda menemukan ada kata kerja utama (Verb) seperti 'was, developed, became, is', berarti preposisi tersebut salah! Ubah menjadi 'because' atau 'although'."
                ),
                ToeflTip(
                    title = "Trik 2: Lenyapkan Kata 'of' di Sisi 'Despite'",
                    detail = "Jika Anda membaca frasa 'despite of the risk' dalam soal, segera pilih kata tersebut sebagai bagian yang salah! 'Despite' tidak boleh dipasangkan dengan 'of'. Ingat: 'Despite = In spite of'."
                ),
                ToeflTip(
                    title = "Trik 3: Rumus Jembatan Timbang untuk Correlative Conjunctions",
                    detail = "Begitu Anda melihat 'not only', 'either', atau 'neither', segera periksa dua hal: Pertama, apakah pasangannya tepat (tidak tertukar nor/or/and)? Kedua, apakah jenis kata di kanan dan kiri pasangan itu sejajar? Jika kiri berupa Kata Benda namun kanan Kata Kerja, maka struktur tersebut pincang dan salah!"
                )
            ),
            questions = listOf(
                Question(
                    id = 501,
                    text = "Marine biologists have discovered that deep-sea creatures can survive extreme cold _________ the absence of sunlight.",
                    optionA = "because",
                    optionB = "in spite of",
                    optionC = "despite of",
                    optionD = "although",
                    correctOption = "B",
                    rationale = "Frasa setelah rumpang 'the absence of sunlight' (ketiadaan sinar matahari) adalah frasa kata benda (noun phrase) yang tidak memiliki kata kerja utama (verb). Kita membutuhkan preposisi. Pilihan A dan D adalah konjungsi (sehingga salah). Pilihan C salah karena kata 'despite' tidak boleh diikuti oleh preposisi 'of'. Maka, pilihan 'in spite of' (B) adalah satu-satunya preposisi yang tepat.",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 502,
                    text = "The flight was (A) canceled (B) because the severe (C) thunderstorm that swept across the region (D) yesterday.",
                    optionA = "canceled",
                    optionB = "because",
                    optionC = "thunderstorm",
                    optionD = "yesterday",
                    correctOption = "B",
                    rationale = "Bagian setelah rumpang 'the severe thunderstorm that swept across the region' hanyalah suatu frasa kata benda yang panjang. Anak kalimat 'that swept...' adalah relative clause (klausa relatif penjelas thunderstorm), sehingga tidak ada kata kerja utama yang mandiri untuk membentuk klausa baru di sini. Karenanya, penggunaan konjungsi 'because' adalah salah dan harus digantikan oleh preposisi 'because of'. Markah B salah.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 503,
                    text = "The new regional library is not only spacious and well-equipped _________ environmentally friendly.",
                    optionA = "but it also",
                    optionB = "but also",
                    optionC = "and also",
                    optionD = "also",
                    correctOption = "B",
                    rationale = "Struktur correlative conjunction berpasangan yang ditandai oleh frasa 'not only' membutuhkan pelengkap seimbang yaitu 'but also'. Karena setelah 'not only' diikuti kata sifat 'spacious and well-equipped', maka setelah 'but also' harus diikuti kata sifat sejajar 'environmentally friendly'. Jawaban yang tepat dan menghemat struktur adalah 'but also' (B).",
                    type = QuestionType.STRUCTURE
                ),
                Question(
                    id = 504,
                    text = "In spite of (A) she had (B) little formal (C) training (D) in business, she successfully managed a profitable enterprise.",
                    optionA = "In spite of",
                    optionB = "little formal",
                    optionC = "training",
                    optionD = "in",
                    correctOption = "A",
                    rationale = "Bagian setelah rumpang 'she had little formal training in business' adalah sebuah klausa lengkap yang dipandu secara sempurna oleh subjek 'she' dan kata kerja utama 'had'. Oleh sebab itu, penggunaan preposisi kontras 'In spite of' (A) adalah keliru secara struktural dan harus diganti dengan konjungsi kontras seperti 'Although' atau 'Even though'.",
                    type = QuestionType.WRITTEN_EXPRESSION
                ),
                Question(
                    id = 505,
                    text = "To combat inflation, the central bank must _________ interest rates or restrict the money supply.",
                    optionA = "neither raise",
                    optionB = "either raise",
                    optionC = "both raise",
                    optionD = "raising",
                    correctOption = "B",
                    rationale = "Perhatikan kata sambung tunggal 'or' yang menghubungkan tindakan kedua kalimat ('or restrict...'). Pasangan kata berpasangan (correlative conjunction) untuk elemen 'or' adalah 'either'. Pilihan 'either raise' (B) melahirkan struktur sejajar/paralel yang sempurna karena menyeimbangkan dua kata kerja aksi ber-tata bahasa sejajar: 'raise interest rates' (V1) atau 'restrict the money supply' (V1).",
                    type = QuestionType.STRUCTURE
                )
            )
        )
    )

    val modules: List<ToeflModule> = baseModules.map { module ->
        val generated = generateAdditionalQuestions(moduleId = module.id, baseCount = module.questions.size, targetTotal = 40)
        module.copy(questions = module.questions + generated)
    }

    fun getModuleById(id: Int): ToeflModule? = modules.find { it.id == id }

    fun getQuestionById(id: Int): Question? {
        return modules.flatMap { it.questions }.find { it.id == id }
    }

    private fun generateAdditionalQuestions(moduleId: Int, baseCount: Int, targetTotal: Int): List<Question> {
        val result = mutableListOf<Question>()
        val needed = targetTotal - baseCount
        
        val topics = listOf(
            "photosynthesis in tropical plants", "archaeological discoveries on ancient Maya", "geological study of volcanic rock layers", 
            "astronomical calculations on dark matter", "linguistic evolution of Semitic dialects", "marine biology inside deep marine basins", 
            "neoclassical architecture of urban city centers", "thermodynamic law of internal energy", "paleontological fossil traces of Miocene mammals", 
            "meteorological forecasting of dry monsoon seasons", "botanical cataloging of alpine flora seeds", "neuroscience of cognitive mapping systems"
        )
        
        val subjects = listOf(
            "the research team", "a prominent research scholar", "the administrative board", "the deep-sea exploration crew",
            "the archaeological expedition", "a group of senior scientists", "the university task force", "a team of expert geologists"
        )
        
        for (i in 0 until needed) {
            val qId = moduleId * 100 + (baseCount + i + 1)
            val topic = topics[i % topics.size]
            val subject = subjects[i % subjects.size]
            
            val question = when (moduleId) {
                1 -> { // Sentence Structure - tests subjects, verbs, and connectors.
                    val text = when (i % 3) {
                        0 -> "________ of the academic research on $topic has been published in international physics journals recently."
                        1 -> "A highly specialized field within $topic, ________ study how various distinct elements interact over time."
                        else -> "Although the $subject conducted numerous tests on $topic, ________ found no definitive proof."
                    }
                    
                    val optA = when (i % 3) {
                        0 -> "Much"
                        1 -> "scientists"
                        else -> "they"
                    }
                    val optB = when (i % 3) {
                        0 -> "That much"
                        1 -> "they are scientists"
                        else -> "there are"
                    }
                    val optC = when (i % 3) {
                        0 -> "Is much"
                        1 -> "who are scientists"
                        else -> "which"
                    }
                    val optD = when (i % 3) {
                        0 -> "Highly much"
                        1 -> "were scientists"
                        else -> "with"
                    }
                    
                    Question(
                        id = qId,
                        text = text,
                        optionA = optA,
                        optionB = optB,
                        optionC = optC,
                        optionD = optD,
                        correctOption = "A",
                        rationale = "Diuji kemampuan mengidentifikasi Subject-Verb yang utuh secara gramatikal. Pilihan (A) melengkapi subjek kalimat tanpa menambahkan kata kerja sampingan atau konektor subordinat yang merusak struktur.",
                        type = QuestionType.STRUCTURE
                    )
                }
                2 -> { // Verb Form and Tenses - S-V agreement, perfect aspect, passive voice, subjunctive
                    val text = when (i % 3) {
                        0 -> "By the time the $subject completed the study of $topic, the team ________ another anomaly."
                        1 -> "The board highly recommended that the lead researcher ________ the data on $topic before submission."
                        else -> "Since the inception of the project on $topic, the research group ________ several milestones."
                    }
                    val optA = when (i % 3) {
                        0 -> "had discovered"
                        1 -> "review"
                        else -> "has achieved"
                    }
                    val optB = when (i % 3) {
                        0 -> "has discovered"
                        1 -> "reviews"
                        else -> "achieved"
                    }
                    val optC = when (i % 3) {
                        0 -> "discovers"
                        1 -> "reviewed"
                        else -> "will achieve"
                    }
                    val optD = when (i % 3) {
                        0 -> "discovered"
                        1 -> "has reviewed"
                        else -> "achieving"
                    }
                    
                    Question(
                        id = qId,
                        text = text,
                        optionA = optA,
                        optionB = optB,
                        optionC = optC,
                        optionD = optD,
                        correctOption = "A",
                        rationale = "Diuji keselarasan waktu (tenses) dan aturan gramatikal kata kerja. Pilihan (A) mengikuti aturan tenses lampau/perfect atau aturan subjuntif (subjunctive clause) dengan kata kerja dasar.",
                        type = if (i % 2 == 0) QuestionType.STRUCTURE else QuestionType.WRITTEN_EXPRESSION
                    )
                }
                3 -> { // Noun and Pronouns - Uncountables, plural irregulars, pronoun agreement
                    val (text, optionsList, correctOption) = when (i % 3) {
                        0 -> Triple("The administrative board (A) provided critical (B) research (C) advices (D) on $topic last month.", listOf("department", "provided", "research", "advices"), "D")
                        1 -> Triple("Although the $topic studies are fascinating, (A) many (B) of it (C) contain major statistical flaws (D).", listOf("studies", "many", "of it", "contain"), "C")
                        else -> Triple("The new catalog (A) contains many (B) rare (C) bacteriums (D) found in hydrothermal vents.", listOf("catalog", "many", "rare", "bacteriums"), "D")
                    }
                    val rationaleStr = when (i % 3) {
                        0 -> "Kata 'advice/research' adalah uncountable noun, tidak boleh memiliki bentuk jamak diakhiri '-s' (advices salah)."
                        1 -> "Pilihan 'of it' salah karena kata ganti (it) merujuk pada 'studies' yang berbentuk jamak, sehingga seharusnya diganti 'of them'."
                        else -> "Kata 'bacteriums' salah secara irregular plural. Bentuk jamak dari bacterium adalah 'bacteria'."
                    }
                    Question(
                        id = qId,
                        text = text,
                        optionA = optionsList[0],
                        optionB = optionsList[1],
                        optionC = optionsList[2],
                        optionD = optionsList[3],
                        correctOption = correctOption,
                        rationale = rationaleStr,
                        type = QuestionType.WRITTEN_EXPRESSION
                    )
                }
                4 -> { // Adjective and Adverbs - Modifiers, linking verbs
                    val (text, optionsList, correctOption) = when (i % 3) {
                        0 -> Triple("The presentation (A) on $topic sounded (B) beautifully (C) to the researchers assembled yesterday (D).", listOf("presentation", "sounded", "beautifully", "assembled"), "C")
                        1 -> Triple("The department (A) developed (B) an extreme (C) efficient method to study $topic (D).", listOf("department", "developed", "extreme", "method"), "C")
                        else -> Triple("The team (A) easy (B) solved (C) the $topic equation under pressure (D).", listOf("team", "easy", "solved", "equation"), "B")
                    }
                    val rationaleStr = when (i % 3) {
                        0 -> "Kata 'sounded' bertindak sebagai linking verb yang menghendaki kata sifat (beautiful) sebagai pelengkap, bukan adverb (beautifully)."
                        1 -> "Kata sifat 'efficient' harus dimodifikasi oleh adverb, sehingga bentuk 'extreme' salah dan harus diganti 'extremely'."
                        else -> "Verb aksi 'solved' diterangkan dengan adverb de-sufiks '-ly' yaitu 'easily'."
                    }
                    Question(
                        id = qId,
                        text = text,
                        optionA = optionsList[0],
                        optionB = optionsList[1],
                        optionC = optionsList[2],
                        optionD = optionsList[3],
                        correctOption = correctOption,
                        rationale = rationaleStr,
                        type = QuestionType.WRITTEN_EXPRESSION
                    )
                }
                5 -> { // Preposition and Conjunction - because vs because of, despite vs although, parallel structures
                    val text = when (i % 3) {
                        0 -> "The research on $topic was delayed ________ the sudden and intense weather conditions in the region."
                        1 -> "They decided to either pursue deeper research in $topic ________ publish their preliminary findings."
                        else -> "______ the $subject had limited funding for $topic, they achieved brilliant results."
                    }
                    val optA = when (i % 3) {
                        0 -> "because of"
                        1 -> "or"
                        else -> "Although"
                    }
                    val optB = when (i % 3) {
                        0 -> "because"
                        1 -> "nor"
                        else -> "Despite"
                    }
                    val optC = when (i % 3) {
                        0 -> "although"
                        1 -> "and also"
                        else -> "In spite of"
                    }
                    val optD = when (i % 3) {
                        0 -> "despite of"
                        1 -> "but also"
                        else -> "Because of"
                    }
                    
                    Question(
                        id = qId,
                        text = text,
                        optionA = optA,
                        optionB = optB,
                        optionC = optC,
                        optionD = optD,
                        correctOption = "A",
                        rationale = "Diuji kebenaran tata bahasa pemakaian preposisi dan konjungsi serta struktur paralel. Pilihan (A) mengikuti aturan pembedaan preposisi/konjungsi murninya.",
                        type = QuestionType.STRUCTURE
                    )
                }
                else -> throw IllegalArgumentException()
            }
            result.add(question)
        }
        return result
    }
}
