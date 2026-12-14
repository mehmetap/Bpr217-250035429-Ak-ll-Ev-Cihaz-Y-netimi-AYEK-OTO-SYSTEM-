public interface Zamanlanabilir {
    void zamanla(int dakika);
    int getKalanDakika();

    default String zamanlayiciDurumu() {
        int kalanDakika = getKalanDakika();
        if (kalanDakika == 0) {
            return "Zamanlayıcı kurulmadı.";
        }
        return kalanDakika + " dk sonra kapanacak.";
    }
}
