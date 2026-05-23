package cn.com.tg;

import java.util.PriorityQueue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.servlet.MultipartAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 应用启动类
 *
 * @author xuja
 * @version V1.0
 * @Package Application
 * @Description:
 * @date 2019-12-24 15:29:12
 */
@EnableAutoConfiguration(exclude = {MultipartAutoConfiguration.class})
@EnableTransactionManagement
@SpringBootApplication
public class Application {

    /**
     * 主函数
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

//    /**
//     * 主函数
//     */
//    public static void main(String[] args) {
//       int inputNumber[] = {8,4,6,12};
//       int size = inputNumber.length;
//        System.out.println("sumNumnberCost:"+sumNumnberCost(inputNumber,size));
//    }
//
//    /**
//     * 计算总长度
//     *
//     * @param array
//     * @param n
//     * @return
//     * */
//    public static int sumNumnberCost(int array[],int n){
//        // 初始化总长度
//        int result = 0;
//
//        // 创建一个队列存放绳子
//        PriorityQueue<Integer> queue = new PriorityQueue<>();
//
//        for(int i=0;i<n;i++){
//            queue.add(array[i]);
//        }
//
//        while(queue.size()>1){
//            // 绳子两端
//            int first = queue.poll();
//            int second = queue.poll();
//
//            result += first+second;
//            queue.add(first+second);
//        }
//
//        return result;
//    }

}
