package com.jd.chatagent.entity.to;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.List;

@Data
public class CourseQueryCondition {
    @ToolParam(required = false, description = "课程类型：编程、设计、自媒体、其它")
    private String type;

    @ToolParam(required = false, description = "学历要求：0-无、1-初中、2-高中、3-大专、4-本科及以上")
    @TableField("edu")
    private String education;

    @ToolParam(required = false, description = "排序方式")
    private List<Sort> sorts;

    @Data
    public static class Sort {
        @ToolParam(required = false, description = "排序字段：price/duration")
        private String field;

        @ToolParam(required = false, description = "是否升序：true/false")
        private Boolean asc;

    }

}
