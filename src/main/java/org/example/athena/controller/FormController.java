package org.example.athena.controller;


import lombok.RequiredArgsConstructor;
import org.example.athena.dto.FormDTO;
import org.example.athena.entity.FormData;
import org.example.athena.repository.FormDataRepository;
import org.example.athena.vo.Result;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/form")
@RequiredArgsConstructor
public class FormController {

    private final FormDataRepository formRepository;

    @PostMapping("/save")
    public Result<Void> saveForm(@RequestBody FormDTO dto) {
        FormData formData = new FormData();
        formData.setFormName(dto.getFormName());
        formData.setFormJson(dto.getFormJson());
        formData.setCreateTime(new Date());
        formData.setUpdateTime(new Date());
        // 实际项目中应从Token获取用户ID，这里暂时设为1
        formData.setCreateUser(1);

        formRepository.save(formData);
        return Result.success();
    }

    @GetMapping("/list")
    public Result<List<FormData>> getFormList() {
        return Result.success(formRepository.findAll());
    }
}