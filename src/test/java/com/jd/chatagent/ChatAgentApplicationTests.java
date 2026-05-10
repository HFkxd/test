package com.jd.chatagent;

import com.jd.chatagent.entity.po.Course;
import com.jd.chatagent.entity.po.School;
import com.jd.chatagent.entity.to.CourseQueryCondition;
import com.jd.chatagent.tools.CourseTools;
import org.junit.jupiter.api.Test;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
class ChatAgentApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private CourseTools courseTools;

	@Autowired
	private OpenAiEmbeddingModel openAiEmbeddingModel;

	@Test
	public void test() {
		float[] outEmbedding = openAiEmbeddingModel.embed("你好");
		System.out.println(Arrays.toString(outEmbedding));
	}

	@Test
	public void testQueryCourse() {
		// 1. 构造查询条件
		CourseQueryCondition condition = new CourseQueryCondition();
		condition.setType("编程");
		condition.setEducation("4");

		// 2. 调用工具方法
		List<Course> list = courseTools.queryCourse(condition);

		// 3. 输出结果
		System.out.println("查询到课程数量：" + list.size());
		list.forEach(System.out::println);
	}

	@Test
	public void testQuerySchool() {
		List<School> schools = courseTools.querySchool();
		System.out.println("校区数量：" + schools.size());
		schools.forEach(System.out::println);
	}

	@Test
	public void testCreateReservation() {
		Integer id = courseTools.creatCourseReservation(
				"JavaEE",
				"张三",
				"13800138000",
				"北京校区",
				"想试听一下"
		);
		System.out.println("预约成功，单号：" + id);
	}



}
