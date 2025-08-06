class LinearSearch{
    public static void main(String[] args){
        int[] numbers = {5, 10, 15, 20, 25};
        int key = 20; //number to search

        boolean found = false;

        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] == key){
                System.out.println("number found at index:"+i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("number not found in the array.");           
        }
    }
}