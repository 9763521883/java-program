class Parent {
    {
        void meth () {
        // Parent Logic
        System.out.println("Hello");
    }
    }

    class Child extends Parent {
        @Override
        void meth() {
            // Child Logic
            System.out.println("Bye");
        }

        public static void main(String[] args) {
            Child c = new Child();
            c.meth();
        }
    }
}
