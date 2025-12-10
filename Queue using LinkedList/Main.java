class Main {
    public static void main(String[] args) {
        Queue que = new Queue();

        que.add(10);
        que.add(20);
        que.add(30);
        que.add(50);
        que.add(70);

        System.out.println(que.peek());
        System.out.println(que.remove());
        System.out.println(que.peek());
        System.out.println(que.size());
        System.out.println(que.isEmpty());
        System.out.println(que.contains(12));

        que.remove();
        que.remove();
        que.remove();
        que.remove();

        System.out.println(que.isEmpty());
        que.remove();



    }
}