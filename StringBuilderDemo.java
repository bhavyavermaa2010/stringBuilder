public class StringBuilderDemo {
    public static void main(String[] args) {
        // StringBuilder object create
        StringBuilder sb = new StringBuilder("Hello");

        // Append (add at end)
        sb.append(" World");
        System.out.println("After append: " + sb);

        // Insert at index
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

        // Length and capacity
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
         System.out.println("Bhavya Verma is a good girl");

    }
}=