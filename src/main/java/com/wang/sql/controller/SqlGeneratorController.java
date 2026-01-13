package com.wang.sql.controller;

import com.wang.sql.dto.GeneratorDTO;
import com.wang.sql.service.SqlGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SqlGeneratorController {

    @Autowired
    private SqlGeneratorService sqlGeneratorService;

    //上传模板
    @PostMapping("/sql/template/upload")
    public void uploadTemplate(){
        //调用sqlGeneratorService

    }



    /**
     * 根据模板生成对应sql
     * 1.调用sqlGeneratorService的generator方法,将该方法生成的文件返回给前端
     * 2.
     */
    @PostMapping("/sql/generator")
    public void generator(@RequestBody GeneratorDTO generatorDTO){
        sqlGeneratorService.generator(generatorDTO);
    }


    //删除模板
    @PostMapping("/sql/template/delete")
    public void deleteTemplate(){

    }
}
