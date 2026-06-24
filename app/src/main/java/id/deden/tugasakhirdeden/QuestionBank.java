package id.deden.tugasakhirdeden;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    private static List<Question> allQuestions;

    public static List<Question> getAll() {
        if (allQuestions == null) init();
        return allQuestions;
    }

    public static List<Question> get(String category, String difficulty, int limit) {
        if (allQuestions == null) init();
        List<Question> result = new ArrayList<>();
        for (Question q : allQuestions) {
            boolean catMatch  = category.equals("ALL")   || q.getCategory().equals(category);
            boolean diffMatch = difficulty.equals("ALL") || q.getDifficulty().equals(difficulty);
            if (catMatch && diffMatch) result.add(q);
        }
        Collections.shuffle(result);
        return result.subList(0, Math.min(limit, result.size()));
    }

    private static void init() {
        allQuestions = new ArrayList<>();
        int id = 1;

        // ── MATEMATIKA – EASY (10 Soal) ───────────────────────
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 5 + 3?", "6", "7", "8", "9", "C", "5 + 3 = 8", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 10 - 4?", "4", "5", "6", "7", "C", "10 - 4 = 6", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Ada 3 apel di meja, ditambah 2 apel lagi. Berapa totalnya?", "4", "5", "6", "7", "B", "3 + 2 = 5", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 2 × 4?", "6", "7", "8", "9", "C", "2 × 4 = 8", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Bilangan manakah yang paling besar?", "25", "12", "37", "19", "C", "37 adalah yang terbesar", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 7 + 7?", "12", "13", "14", "15", "C", "7 + 7 = 14", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 20 - 5?", "10", "15", "20", "25", "B", "20 - 5 = 15", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 4 × 3?", "10", "11", "12", "13", "C", "4 × 3 = 12", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Berapa hasil dari 12 ÷ 2?", "4", "5", "6", "7", "C", "12 / 2 = 6", null));
        allQuestions.add(new Question(id++, "MATH", "EASY", "Bilangan genap setelah 8 adalah...", "7", "9", "10", "11", "C", "8, 10, 12...", null));

        // ── MATEMATIKA – MEDIUM (10 Soal) ─────────────────────
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 15 × 6?", "80", "85", "90", "95", "C", "15 × 6 = 90", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Harga 1 buku 12rb, beli 3 buku totalnya?", "30rb", "34rb", "36rb", "38rb", "C", "12rb x 3 = 36rb", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 144 ÷ 12?", "10", "11", "12", "13", "C", "144 / 12 = 12", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Luas persegi dengan sisi 7 cm adalah...", "14 cm²", "28 cm²", "49 cm²", "56 cm²", "C", "7 x 7 = 49", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 25 × 4?", "75", "100", "125", "150", "B", "25 x 4 = 100", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 150 - 75?", "65", "75", "85", "95", "B", "150 - 75 = 75", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Keliling persegi dengan sisi 5 cm adalah...", "10 cm", "15 cm", "20 cm", "25 cm", "C", "4 x 5 = 20", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 9 × 9?", "72", "81", "90", "99", "B", "9 x 9 = 81", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 250 ÷ 5?", "40", "50", "60", "70", "B", "250 / 5 = 50", null));
        allQuestions.add(new Question(id++, "MATH", "MEDIUM", "Berapa hasil dari 12 + 13 + 14?", "37", "38", "39", "40", "C", "12+13+14 = 39", null));

        // ── MATEMATIKA – HARD (10 Soal) ───────────────────────
        allQuestions.add(new Question(id++, "MATH", "HARD", "Jika 3x + 7 = 22, berapa nilai x?", "3", "4", "5", "6", "C", "3x=15, x=5", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Berapa nilai dari akar kuadrat 225?", "13", "14", "15", "16", "C", "15 x 15 = 225", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Jika 5x - 10 = 40, berapa nilai x?", "8", "9", "10", "11", "C", "5x=50, x=10", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Luas lingkaran dengan jari-jari 7 cm (π=22/7) adalah...", "144 cm²", "154 cm²", "164 cm²", "174 cm²", "B", "πr² = 22/7 * 49 = 154", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Volume kubus dengan sisi 5 cm adalah...", "75 cm³", "100 cm³", "125 cm³", "150 cm³", "C", "5 x 5 x 5 = 125", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Berapa nilai dari akar kuadrat 625?", "15", "25", "35", "45", "B", "25 x 25 = 625", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Berapa hasil dari 12 pangkat 2 (12²)?", "124", "134", "144", "154", "C", "12 x 12 = 144", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Berapa hasil dari (20 + 30) × 2?", "80", "90", "100", "110", "C", "50 x 2 = 100", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Suku ke-5 dari barisan 2, 4, 6, 8, ... adalah...", "10", "12", "14", "16", "A", "Pola ditambah 2", null));
        allQuestions.add(new Question(id++, "MATH", "HARD", "Besar sudut siku-siku adalah...", "45°", "60°", "90°", "180°", "C", "Sudut siku-siku = 90°", null));

        // ── BAHASA INDONESIA – EASY (10 Soal) ──────────────────
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Apa nama ibu kota Indonesia?", "Surabaya", "Bandung", "Jakarta", "Medan", "C", "Ibu kota RI adalah Jakarta", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Kata 'berlari' terdiri dari berapa suku kata?", "2", "3", "4", "5", "B", "Ber-la-ri", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Sinonim kata 'senang' adalah...", "Sedih", "Bahagia", "Marah", "Takut", "B", "Senang = Bahagia", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Manakah ejaan yang benar?", "Aktifitas", "Aktifitas", "Aktivitas", "Acktivitas", "C", "Baku: Aktivitas", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Lawan kata 'Besar' adalah...", "Luas", "Lebar", "Kecil", "Tinggi", "C", "Lawan besar adalah kecil", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Berapa jumlah huruf vokal (a, i, u, e, o)?", "3", "4", "5", "6", "C", "A, I, U, E, O", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Kata 'makan' jika ditambah imbuhan '-an' menjadi...", "Makanan", "Pemakan", "Dimakan", "Termakan", "A", "Makan + an = Makanan", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Kalimat tanya diakhiri dengan tanda...", "Titik (.)", "Koma (,)", "Tanya (?)", "Seru (!)", "C", "Kalimat tanya pake ?", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Ibu kota Provinsi Jawa Barat adalah...", "Banten", "Semarang", "Bandung", "Yogyakarta", "C", "Jawa Barat = Bandung", null));
        allQuestions.add(new Question(id++, "BAHASA", "EASY", "Sapaan yang tepat di pagi hari adalah...", "Selamat Siang", "Selamat Malam", "Selamat Pagi", "Selamat Sore", "C", "Pagi = Selamat Pagi", null));

        // ── BAHASA INDONESIA – MEDIUM (10 Soal) ────────────────
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Kalimat manakah yang benar tanda bacanya?", "Ke mana?", "Ke mana kamu pergi?", "ke mana?", "Ke mana!", "B", "Tanya pake ?", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Antonim kata 'rajin' adalah...", "Tekun", "Giat", "Malas", "Semangat", "C", "Lawan rajin = malas", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Imbuhan 'me-' pada 'menulis' adalah...", "Awalan", "Akhiran", "Sisipan", "Konfiks", "A", "me- adalah prefiks", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Kalimat efektif adalah kalimat yang...", "Bertele-tele", "Singkat & jelas", "Kiasan", "Berima", "B", "Efektif = Jelas", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Ide pokok dalam sebuah paragraf disebut...", "Kalimat penjelas", "Pikiran utama", "Judul", "Saran", "B", "Ide pokok = Pikiran utama", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Puisi lama 4 baris dengan sajak a-b-a-b disebut...", "Gurindam", "Syair", "Pantun", "Karmina", "C", "Sajak a-b-a-b = Pantun", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Ungkapan 'bunga desa' memiliki arti...", "Bunga di desa", "Gadis tercantik", "Kebun bunga", "Kepala desa", "B", "Idiom: Gadis tercantik", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Penulisan gelar akademik yang benar adalah...", "dr Andi", "dr. Andi", "Dr. Andi", "Andi dr.", "C", "Gelar di depan: Dr.", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Sinonim dari kata 'pandai' adalah...", "Rajin", "Pintar", "Bodoh", "Malas", "B", "Pandai = Pintar", null));
        allQuestions.add(new Question(id++, "BAHASA", "MEDIUM", "Kata penghubung 'dan' termasuk jenis kata...", "Benda", "Sifat", "Konjungsi", "Keterangan", "C", "Penghubung = Konjungsi", null));

        // ── BAHASA INDONESIA – HARD (10 Soal) ──────────────────
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Majas yang menyamakan benda mati dengan manusia?", "Hiperbola", "Personifikasi", "Metafora", "Simile", "B", "Benda mati seolah hidup", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Kalimat 'Darahnya mendidih' menggunakan majas...", "Simile", "Hiperbola", "Personifikasi", "Litotes", "B", "Berlebihan = Hiperbola", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Majas sindiran halus disebut...", "Sarkasme", "Sinisme", "Ironi", "Pleonasme", "C", "Sindiran halus = Ironi", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Kata serapan dari bahasa Inggris 'Design' adalah...", "Desain", "Disain", "Desing", "Desainer", "A", "Baku: Desain", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Kalimat pasif adalah kalimat yang...", "Subjek bekerja", "Subjek dikenai", "Tanpa subjek", "Banyak subjek", "B", "Dikenai pekerjaan", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Karya sastra berupa prosa panjang disebut...", "Cerpen", "Puisi", "Novel", "Drama", "C", "Prosa panjang = Novel", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "KBBI adalah singkatan dari...", "Kitab Bahasa", "Kumpulan Bahasa", "Kamus Besar", "Kamus Bahasa", "C", "Kamus Besar Bahasa Indonesia", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Sajak a-a-a-a pada puisi lama disebut...", "Pantun", "Syair", "Gurindam", "Talibun", "B", "a-a-a-a = Syair", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Gaya bahasa perumpamaan (seperti, laksana) disebut...", "Metafora", "Simile", "Hiperbola", "Litotes", "B", "Perbandingan: Simile", null));
        allQuestions.add(new Question(id++, "BAHASA", "HARD", "Kalimat majemuk setara menggunakan kata hubung...", "Agar", "Sebab", "Dan", "Jika", "C", "Setara: Dan, Atau, Tetapi", null));

        // ── IPA – EASY (10 Soal) ───────────────────────────────
        allQuestions.add(new Question(id++, "IPA", "EASY", "Hewan apakah yang bisa terbang?", "Ikan", "Burung", "Kucing", "Sapi", "B", "Burung punya sayap", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Fotosintesis butuh apa?", "Tanah saja", "Matahari, Air, CO2", "Pupuk", "Debu", "B", "Butuh cahaya & air", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Warna langit cerah?", "Hijau", "Merah", "Biru", "Kuning", "C", "Hamburan cahaya biru", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Manusia bernapas pake?", "Insang", "Kulit", "Paru-paru", "Stomata", "C", "Organ: Paru-paru", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Air membeku pada suhu...", "10°C", "5°C", "0°C", "-5°C", "C", "Titik beku air = 0°C", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Sumber energi terbesar bumi adalah...", "Bulan", "Bintang", "Matahari", "Api", "C", "Matahari sumber energi", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Bagian tumbuhan yang menyerap air di tanah?", "Daun", "Batang", "Akar", "Bunga", "C", "Akar di dalam tanah", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Hewan pemakan rumput disebut...", "Karnivora", "Omnivora", "Herbivora", "Insektivora", "C", "Rumput = Herbivora", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Benda yang dapat ditarik magnet adalah...", "Kayu", "Plastik", "Besi", "Kertas", "C", "Magnet menarik logam/besi", null));
        allQuestions.add(new Question(id++, "IPA", "EASY", "Perubahan uap air menjadi titik-titik air?", "Mencair", "Menguap", "Mengembun", "Membeku", "C", "Uap jadi air = Embun", null));

        // ── IPA – MEDIUM (10 Soal) ────────────────────────────
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Planet terbesar?", "Saturnus", "Uranus", "Jupiter", "Neptunus", "C", "Jupiter paling besar", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Penguapan air jadi awan?", "Kondensasi", "Evaporasi", "Presipitasi", "Infiltrasi", "B", "Uap air = Evaporasi", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Organ pemompa darah?", "Paru-paru", "Hati", "Jantung", "Ginjal", "C", "Jantung pompa darah", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Energi matahari dari proses?", "Fisi", "Bakar", "Fusi Nuklir", "Kimia", "C", "Fusi Hidrogen -> Helium", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Bunyi pantul yang terdengar jelas setelah bunyi asli?", "Gaung", "Gema", "Nada", "Desah", "B", "Pantulan jelas = Gema", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Alat pengukur suhu adalah...", "Barometer", "Anemometer", "Termometer", "Mikrometer", "C", "Suhu = Termometer", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Planet terdekat dari Matahari adalah...", "Venus", "Bumi", "Merkurius", "Mars", "C", "Merkurius paling dekat", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Tulang yang melindungi otak adalah...", "Rusuk", "Panggul", "Tengkorak", "Belakang", "C", "Kepala = Tengkorak", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Perpindahan panas tanpa zat perantara disebut...", "Konduksi", "Konveksi", "Radiasi", "Evaporasi", "C", "Tanpa perantara = Radiasi", null));
        allQuestions.add(new Question(id++, "IPA", "MEDIUM", "Bagian sel yang mengatur aktivitas sel disebut...", "Dinding sel", "Sitoplasma", "Inti sel", "Vakuola", "C", "Inti sel (Nukleus)", null));

        // ── IPA – HARD (10 Soal) ──────────────────────────────
        allQuestions.add(new Question(id++, "IPA", "HARD", "Hukum Newton II: gaya sebanding dengan?", "Kecepatan", "Percepatan", "Massa", "Jarak", "B", "F = m x a", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Simbol kimia 'Fe'?", "Tembaga", "Emas", "Perak", "Besi", "D", "Ferrum = Besi", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Lapisan pelindung sinar UV?", "Troposfer", "Stratosfer", "Lapisan Ozon", "Ionosfer", "C", "Ozon menyerap UV", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Zat hijau pada daun disebut...", "Kloroplas", "Klorofil", "Kromoplas", "Leukoplas", "B", "Hijau daun = Klorofil", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Gaya tarik menarik antara benda bermassa disebut...", "Magnet", "Listrik", "Gravitasi", "Pegas", "C", "Massa -> Gravitasi", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Satuan hambatan listrik adalah...", "Ampere", "Volt", "Ohm", "Watt", "C", "Hambatan = Ohm (Ω)", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Gas yang dibutuhkan dalam proses pembakaran adalah...", "Nitrogen", "Hidrogen", "Oksigen", "Karbon", "C", "Bakar butuh Oksigen", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Pembuluh darah yang membawa darah bersih dari jantung?", "Vena", "Kapiler", "Arteri", "Aorta", "C", "Bersih = Arteri/Nadi", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Lapisan bumi yang paling luar adalah...", "Inti luar", "Mantel", "Kerak bumi", "Inti dalam", "C", "Permukaan = Kerak bumi", null));
        allQuestions.add(new Question(id++, "IPA", "HARD", "Ilmuwan penemu lampu pijar adalah...", "Newton", "Einstein", "Edison", "Tesla", "C", "Lampu = Thomas A. Edison", null));
    }
}
