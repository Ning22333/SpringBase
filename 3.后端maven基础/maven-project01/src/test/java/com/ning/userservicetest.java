package com.ning;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class userservicetest {
//    @BeforeAll//在所有的单元测试方法运行之前运行一次
//    public static void beforeAll() {
//        System.out.println("beforeAll");
//    }
//    @AfterAll//在所有的单元测试方法运行之后运行一次
//    public static void afterAll() {
//        System.out.println("afterAll");
//    }
//    @BeforeEach//在每一个单元测试方法运行之前都会运行一次，通常用于初始化资源
//    public void beforeEach() {
//        System.out.println("beforeEach");
//    }
//    @AfterEach//在每一个单元测试方法运行之后都会运行一次，通常用于释放资源
//    public void afterEach() {
//        System.out.println("afterEach");
//    }
//    @Test
//    public void testgetage(){
//            UserService userService = new UserService();
//            Integer age = userService.getAge("100000201001202230");
//            System.out.println(age);
//
//        }
//    @Test
//    public void testgetgender1(){
//        UserService userService = new UserService();
//        String gender = userService.getGender("100000201001202230");
////        Assertions.assertEquals("女", gender,"断言信息错误");
//        Assertions.assertEquals("男", gender,"断言信息错误");
//    }
//    @Test
//    public void testgetgender2(){
//        UserService userService = new UserService();
//        String gender = userService.getGender("100000201001202230");
//        Assertions.assertThrows(IllegalArgumentException.class, ()->{
//            userService.getGender(null);
//        });
//    }
    @DisplayName("测试性别为男的测试类")
    @ParameterizedTest
    @ValueSource(strings = {"100000201001202230","100000201001202210","100000201001202250"})
    public void testgetgender3(String gender){
        UserService userService = new UserService();
        String gender1 = userService.getGender(gender);
        Assertions.assertEquals("男", gender1,"<UNK>");
    }
    @DisplayName("测试身份证为空的测试类")
    @ParameterizedTest
    @ValueSource(strings = {"100000201001202230","100000201001202210","100000201001202250"})
    public void testgetgender4(String gender){
        UserService userService = new UserService();
        String gender1 = userService.getGender(gender);
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender(null);
        });
    }
    @DisplayName("测试身份证满足18位有效数字的测试类")
    @ParameterizedTest
    @ValueSource(strings = {"100000201001202230","100000201001202210","100000201001202250"})
    public void testgetgender5(String gender){
        UserService userService = new UserService();
        String gender1 = userService.getGender(gender);
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender(null);
        });
    }
    @DisplayName("测试性别为女的测试类")
    @ParameterizedTest
    @ValueSource(strings = {"100000201001202240","100000201001202220","100000201001202260"})
    public void testgetgender6(String gender){
        UserService userService = new UserService();
        String gender1 = userService.getGender(gender);
        Assertions.assertEquals("女", gender1,"<UNK>");
    }
    @DisplayName("测试身份证不满18位有效数字的测试类")
    @ParameterizedTest
    @ValueSource(strings = {"","1000002010012022100","1000002010012022500"})
    public void testgetgender7(String gender){
        UserService userService = new UserService();
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender(gender);
        });
    }
}
