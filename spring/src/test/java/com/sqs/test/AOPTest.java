package com.sqs.test;

import com.sqs.utils.Cal;
import com.sqs.utils.MyInvocationHandler;
import com.sqs.utils.impl.CalImpl;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AOPTest {

    @Test
    public void testCal1(){
        Cal cal = new CalImpl();
        cal.add(1,1);
        cal.sub(2,2);
        cal.mul(3,3);
        cal.div(4,4);
    }

    @Test
    public void testCal2(){
        Cal cal = new CalImpl();
        Cal proxy = (Cal) new MyInvocationHandler().getProxy(cal);
        proxy.add2(1,1);
        proxy.sub2(2,2);
        proxy.mul2(3,3);
        proxy.div2(4,4);
    }

    @Test
    public void testCal3(){
        ApplicationContext ac = new ClassPathXmlApplicationContext("aop.xml");
        Cal proxy = (Cal) ac.getBean("calImpl");//name使用被代理类的类名首字母小写形式
        proxy.add2(1,1);
        proxy.sub2(2,2);
        proxy.mul2(3,3);
        proxy.div2(4,4);
    }
}
