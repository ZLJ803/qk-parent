package com.qk.management.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Dept;
import com.qk.management.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ZLJ
 * @date 2025/9/29 10:31
 * @Description
 */
@RestController
@RequestMapping("/depts")
@Slf4j
@SuppressWarnings("all")
public class DeptController {
    @Autowired
    private DeptService deptService;

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable("id") Integer id){
        log.info("删除部门id:{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改部门:{}",dept);
        deptService.update(dept);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Integer id){
        log.info("查询部门id:{}",id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @GetMapping
    public Result page(
            @RequestParam(name="name",required = false) String name,
            @RequestParam(name="status",required = false) Integer status,
            @RequestParam(name="page",required = true,defaultValue = "1") Integer page,
            @RequestParam(name="pageSize",required = true,defaultValue = "10") Integer pageSize){

        PageResult<Dept> pageResult = deptService.page(name,status,page,pageSize);
        log.info("分页查询部门,参数:部门名称={},部门状态={},当前页码={},每页大小={}", name, status, page, pageSize);
        return Result.success(pageResult);
    }
    @PostMapping
    public Result addDept(@RequestBody Dept dept) {
        log.info("新增部门:{}",dept);
        deptService.addDept(dept);
        return Result.success();
    }
    @GetMapping("/list")
    public Result selectAll(){
        List<Dept> list = deptService.selectAll();
        return Result.success(list);
    }
}
