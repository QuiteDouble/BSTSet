import java.util.Scanner;

public class Main {
    
    private static <T> void print(Set<T> s) {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        for (T t : s) {
            sb.append(String.format("%s ", t));
        }
        sb.append("]");
        System.out.println(sb);
    }

    private static void testString(Set<String> s) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String command = sc.next();
            switch (command) {
                case "add":
                    String sAdd = sc.next();
                    s.add(sAdd);
                    break;
                case "contains":
                    String sContains = sc.next();
                    boolean contains = s.contains(sContains);
                    System.out.printf("%s\n", contains ? "yes" : "no");
                    break;
                case "size":
                    int size = s.size();
                    System.out.println(size);
                    break;
                case "isEmpty":
                    boolean empty = s.isEmpty();
                    System.out.printf("%s\n", empty ? "yes" : "no");
                break;
                case "print":
                    print(s);
                    break;
                default:
                    System.out.printf("Unknown command: %s\n", command);
            }
        }
        sc.close();
    }

    private static void testString(String impl, int size) {
        Set<String> set = null;
        switch (impl) {
            // case "ua":
            //     set = new UnorderedSet<String>(size);
            //     break;
            // case "oa":
            //     set = new OrderedSet<String>(size);
            //     break;
            case "bst":
                set = new BSTSet<String>();
                break;
            // case "avl":
            //     set = new AVLSet<String>();
            //     break;
            default:
                throw new RuntimeException(String.format("Unknown implementation: %s", impl));
        }
        testString(set);
    }

    private static void testInteger(Set<Integer> s) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String command = sc.next();
            switch (command) {
                case "add":
                    int nAdd = sc.nextInt();
                    s.add(nAdd);
                    break;
                case "contains":
                    int nContains = sc.nextInt();
                    boolean contains = s.contains(nContains);
                    System.out.printf("%s\n", contains ? "yes" : "no");
                    break;
                case "size":
                    int size = s.size();
                    System.out.println(size);
                    break;
                case "isEmpty":
                    boolean empty = s.isEmpty();
                    System.out.printf("%s\n", empty ? "yes" : "no");
                break;
                case "print":
                    print(s);
                    break;
                default:
                    System.out.printf("Unknown command: %s\n", command);
            }
        }
        sc.close();
    }

    private static void testInteger(String impl, int size) {
        Set<Integer> set = null;
        switch (impl) {
            // case "ua":
            //     set = new UnorderedSet<Integer>(size);
            //     break;
            // case "oa":
            //     set = new OrderedSet<Integer>(size);
            //     break;
            case "bst":
                set = new BSTSet<Integer>();
                break;
            // case "avl":
            //     set = new AVLSet<Integer>();
            //     break;
            default:
                System.out.println(String.format("Unknown implementation: %s", impl));
        }
        if (set != null) {
            testInteger(set);
        }
    }

    public static void print_usage() {
        System.out.println("usage: java TestSet [i|s] [ua|oa|bst|avl] [size]");
        System.out.println("\tThe first argument is the data type:");
        System.out.println("\t\ti - Integer");
        System.out.println("\t\ts - String");
        System.out.println("\tThe second argument is the set implementation:");
        System.out.println("\t\tua  - unordered array");
        System.out.println("\t\toa  - ordered array");
        System.out.println("\t\tbst - unbalanced BST");
        System.out.println("\t\tavl - balanced BST");
        System.out.println("\tThe third argument is the set size (for array-based implementations)");
    }

    private static void testSet(String dataType, String impl, int size) {
        switch (dataType) {
            case "i":
                testInteger(impl, size);
                break;
            case "s":
                testString(impl, size);
                break;
            default:
                System.out.printf("Invalid data type: %s\n", dataType);
        }
    }

    public static void main(String[] args) {


        if (args.length < 2) {
            print_usage();
            System.exit(0);
        }

        String dataType = args[0];
        String impl = args[1];
        int size = 0;
        if (args.length >= 3) {
            size = Integer.parseInt(args[2]);
        }

        System.out.println("Starting");
        testSet(dataType, impl, size);
        System.out.println("Done");
    }  
}
