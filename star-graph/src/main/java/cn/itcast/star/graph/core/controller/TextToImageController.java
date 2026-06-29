package cn.itcast.star.graph.core.controller;

import cn.itcast.star.graph.core.dto.common.PageRequestDto;
import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.request.CanelTaskResDto;
import cn.itcast.star.graph.core.dto.request.Text2ImageResDto;
import cn.itcast.star.graph.core.dto.respone.Text2ImageReqDto;
import cn.itcast.star.graph.core.service.Text2ImageService;
import cn.itcast.star.graph.core.utils.UserUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/authed/1.0/t2i")
public class TextToImageController {

    @Autowired
    private Text2ImageService text2ImageService;

    @PostMapping("/propmt")
    public Result<Text2ImageReqDto> propmt(@RequestBody @Validated Text2ImageResDto text2ImageResDto) {
        return Result.ok(text2ImageService.propmt(text2ImageResDto));
    }

    @PostMapping("/canel")
    public Result<String> canel(@RequestBody @Validated CanelTaskResDto canelTaskResDto) {
        return Result.ok(text2ImageService.canel(canelTaskResDto));
    }

    @PostMapping("/list")
    public String list(@RequestBody PageRequestDto pageRequestDto) {
        System.out.println("用户ID是："+UserUtils.getUser().getId());
        return "hello";
    }
}
