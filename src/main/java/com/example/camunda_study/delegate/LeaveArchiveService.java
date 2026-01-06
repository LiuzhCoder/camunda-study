package com.example.camunda_study.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class LeaveArchiveService implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
// 1. 获取流程变量 (类似于 map.get("key"))
        // 注意：getVariable 拿出来的是 Object，需要强转类型
        Integer days = (Integer) execution.getVariable("days");
        String name = (String) execution.getVariable("name");

        // 防止空指针的防御性代码（新手习惯）
        if (days == null) {
            days = 0;
        }

        System.out.println("=========================================");
        System.out.println("【系统自动执行】");
        System.out.println("申请人：" + name);
        System.out.println("请假天数：" + days);

        // 2. 模拟业务逻辑处理
        if (days > 3) {
            System.out.println(">> 这是一个长假，正在触发高级审批流通知...");
        } else {
            System.out.println(">> 这是一个短假，流程快速归档。");
        }
        System.out.println("=========================================");
    }
}
