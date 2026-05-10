package com.jd.chatagent.tools;

import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.jd.chatagent.entity.po.Course;
import com.jd.chatagent.entity.po.CourseReservation;
import com.jd.chatagent.entity.po.School;
import com.jd.chatagent.entity.to.CourseQueryCondition;
import com.jd.chatagent.service.ICourseReservationService;
import com.jd.chatagent.service.ICourseService;
import com.jd.chatagent.service.ISchoolService;
import lombok.RequiredArgsConstructor;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CourseTools {

    private final ICourseService courseService;
    private final ISchoolService schoolService;
    private final ICourseReservationService courseReservationService;

    @Tool(description = "根据条件查询看课程")
    public List<Course> queryCourse(@ToolParam(description = "查询的条件") CourseQueryCondition condition) {
        if (condition == null) {
            return courseService.list();
        }
        QueryChainWrapper<Course> wrapper = courseService.query()
                .eq(condition.getType() != null, "type", condition.getType())
                .le(condition.getEducation() != null, "edu", condition.getEducation());
        if(condition.getSorts() != null && !condition.getSorts().isEmpty()) {
            for (CourseQueryCondition.Sort sort : condition.getSorts()) {
                wrapper.orderBy(true, sort.getAsc(), sort.getField());
            }
        }
        return wrapper.list();
    };


    @Tool(description = "查询所有校区")
    public List<School> querySchool() {
        return schoolService.list();
    };


    @Tool(description = "生成预约单，返回单号")
    public Integer creatCourseReservation(@ToolParam(description = "预约课程") String course,
                                          @ToolParam(description = "学生姓名") String studentName,
                                          @ToolParam(description = "联系方式") String contactInfo,
                                          @ToolParam(description = "预约校区") String school,
                                          @ToolParam(description = "备注") String remark) {
        CourseReservation courseReservation = new CourseReservation();
        courseReservation.setCourse(course);
        courseReservation.setStudentName(studentName);
        courseReservation.setContactInfo(contactInfo);
        courseReservation.setSchool(school);
        courseReservation.setRemark(remark);
        courseReservationService.save(courseReservation);
        return courseReservation.getId();

    };

}
