package cn.mewio.test;

import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;

/**
 * 单元测试
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ApiTest {

    @Test
    public void test() {
        log.info("测试完成");
    }

    @Test
    public void query_unanswered_question() throws IOException {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();

        HttpGet get = new HttpGet("https://api.zsxq.com/v2/groups/28885518425541/topics");
        get.addHeader("Cookie", "_c_WBKFRo=vDvo1hEd3ow4aiapZIJR1p7YenpbCTPs370BgGqQ; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%22585248511842814%22%2C%22first_id%22%3A%2219622cf376a1a0-0f14821266ae518-4c657b58-1350728-19622cf376b1d3f%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTk2MjJjZjM3NmExYTAtMGYxNDgyMTI2NmFlNTE4LTRjNjU3YjU4LTEzNTA3MjgtMTk2MjJjZjM3NmIxZDNmIiwiJGlkZW50aXR5X2xvZ2luX2lkIjoiNTg1MjQ4NTExODQyODE0In0%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%22585248511842814%22%7D%2C%22%24device_id%22%3A%2219622cf376a1a0-0f14821266ae518-4c657b58-1350728-19622cf376b1d3f%22%7D; zsxq_access_token=DFC4C75D-94DB-449C-AF3B-A1B1501FF9C2_78712396E1347897; abtest_env=product");
        get.addHeader("Content-Type", "application/json;charset=utf8");

        CloseableHttpResponse response = httpClient.execute(get);
        if (response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
            String res = EntityUtils.toString(response.getEntity());
            System.out.println(res);
        } else {
            System.out.println(response.getStatusLine().getStatusCode());
        }
    }

    @Test
    public void answer() throws IOException {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();

        HttpPost post = new HttpPost("https://api.zsxq.com/v2/topics/14588424218421142/comments");
        post.addHeader("Cookie", "_c_WBKFRo=vDvo1hEd3ow4aiapZIJR1p7YenpbCTPs370BgGqQ; sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%22585248511842814%22%2C%22first_id%22%3A%2219622cf376a1a0-0f14821266ae518-4c657b58-1350728-19622cf376b1d3f%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTk2MjJjZjM3NmExYTAtMGYxNDgyMTI2NmFlNTE4LTRjNjU3YjU4LTEzNTA3MjgtMTk2MjJjZjM3NmIxZDNmIiwiJGlkZW50aXR5X2xvZ2luX2lkIjoiNTg1MjQ4NTExODQyODE0In0%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%22585248511842814%22%7D%2C%22%24device_id%22%3A%2219622cf376a1a0-0f14821266ae518-4c657b58-1350728-19622cf376b1d3f%22%7D; zsxq_access_token=DFC4C75D-94DB-449C-AF3B-A1B1501FF9C2_78712396E1347897; abtest_env=product");
        post.addHeader("Content-Type", "application/json;charset=utf8");
        
        String paramJson = """
                {
                  "req_data": {
                    "text": "我也不会\\n",
                    "image_ids": [],
                    "mentioned_user_ids": []
                  }
                }
                """;

        StringEntity stringEntity = new StringEntity(paramJson, ContentType.create("test/json", "utf-8"));
        post.setEntity(stringEntity);

        CloseableHttpResponse response = httpClient.execute(post);
        if (response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
            String res = EntityUtils.toString(response.getEntity());
            System.out.println(res);
        } else {
            System.out.println(response.getStatusLine().getStatusCode());
        }
    }

}
