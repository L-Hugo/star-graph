package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.core.dto.request.CanelTaskResDto;
import cn.itcast.star.graph.core.dto.request.Text2ImageResDto;
import cn.itcast.star.graph.core.dto.respone.Text2ImageReqDto;

public interface Text2ImageService {

    Text2ImageReqDto propmt(Text2ImageResDto text2ImageResDto);

    String canel(CanelTaskResDto canelTaskResDto);
}
