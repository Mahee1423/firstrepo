package gutPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream04 {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(2, 3, 4, 2, 4, 5, 6, 7);

        List<Integer> res = nums.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(res);
    }
}