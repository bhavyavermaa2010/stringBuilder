public class StringBufferDemo {
    public static void main(String[] args) {
        // Create StringBuffer object
        StringBuffer sb = new StringBuffer("Hello");

        // Append text
        sb.append(" World");
        System.out.println("After append: " + sb);

        // Insert text
        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        // Replace characters
        sb.replace(6, 10, "Python");
        System.out.println("After replace: " + sb);

        // Delete characters
        sb.delete(6, 12);
        System.out.println("After delete: " + sb);

        // Reverse string
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // Length and Capacity
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}
