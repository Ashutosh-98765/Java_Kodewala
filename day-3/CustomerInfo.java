class CustomerInfo {
    public static void main(String[] args) {
        String firstName = args[0];
        String lastName = args[1];
        String email = args[2];

        StringBuilder address = new StringBuilder();
        for (int i = 3; i < args.length; i++) {
            address.append(args[i]).append(" ");
        }

        System.out.println(firstName + " " + lastName + " " + email + " " + address.toString().trim());
    }
}