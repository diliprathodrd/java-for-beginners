public class MutableStrings {
    static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Navin");
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append(" Reddy");
        System.out.println(sb);

//        String str = sb.toString();
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.insert(2, "v");
        System.out.println(sb);
    }
}
