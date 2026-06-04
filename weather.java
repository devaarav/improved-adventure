class Weather {
    public static void main(String[] args) {
        weather();
    }

    public static void weather() {
        boolean sunny = true;
        boolean hot = false;
        if (sunny) {
            System.out.println("It's a sunny day");
            if (hot) {
                System.out.println("It's also hot");
            } else {
                System.out.println("It's not hot");
            }
        } else {
            System.out.println("It's not a sunny day");
        }
    }
}