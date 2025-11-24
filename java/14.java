class Arithmetic {

    public Integer sum(Integer[] ints) {
        int s = 0;
        for (Integer x : ints) s += x;
        return s;
    }

    public String sum(String[] arr) {
        String r = "";
        for (String s : arr) r += s;
        return r;
    }
}