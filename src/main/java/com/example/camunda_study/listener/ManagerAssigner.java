package com.example.camunda_study.listener;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Component;

@Component
public class ManagerAssigner implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        //查询申请人
        String name =(String) delegateTask.getVariable("name");
        if ("Alice".equals(name)){
            delegateTask.setAssignee("bob");
            System.out.println(">>> 任务已分配给经理：Bob");
        }else{
            delegateTask.setAssignee("admin");
            System.out.println(">>> 任务已分配给经理：admin");
        }
    }
}
