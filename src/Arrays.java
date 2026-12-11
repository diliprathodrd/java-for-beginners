public class Arrays{
    static void main(String[] args) {
        int nums[] = {3, 7, 4, 2};
        System.out.println(nums[0]);

        nums[1] = 6;
        System.out.println(nums[1]);

        int nums2[] = new int[4];
        System.out.println(nums2[1]);

        nums2[0] = 4;
        nums2[1] = 8;
        nums2[2] = 12;
        nums2[3] = 16;

        for (int i = 0; i < nums2.length; i++){
            System.out.println(nums2[i]);
        }
    }
}
