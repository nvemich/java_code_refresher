public class StringBuilder_test {
    public static void main(String[] args) {
        StringBuilder stringer = new StringBuilder("Yo ");
        stringer.append(" Sup,");
        stringer.delete(2,3);

        String result = stringer.toString();
        System.out.println(result);
    }
}
