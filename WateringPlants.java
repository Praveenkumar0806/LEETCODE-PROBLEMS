class WateringPlants{
    public int wateringPlants(int[] a, int n) {
       int tmp = n;
        int step = 0;

        for (int i = 0; i < a.length; i++) {

            step++;

            if (n < a[i]) {
                step += i * 2;
                n = tmp;
            }

            n = n - a[i];
        }
    return step;
    }
}