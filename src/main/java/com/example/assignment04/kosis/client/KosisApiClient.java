package com.example.assignment04.kosis.client;

import com.example.assignment04.common.exception.BusinessException;
import com.example.assignment04.common.response.code.ErrorCode;
import com.example.assignment04.kosis.dto.KosisStatisticResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
public class KosisApiClient {

    private final RestClient restClient;

    @Value("${external-api.kosis.uri}") //yml 파일에서 설정한 uri 받아오기
    private String kosisApiUrl;

    //RestClient에서 Bean 등록 후 컨테이너에 있잖슴? 그거 @Qualifier 애노테이션 써서 이름이 kosisRestClient인 녀석 붙잡아서 사용하겠다 의미임
    public KosisApiClient(@Qualifier("kosisRestClient") RestClient restClient) {
        this.restClient = restClient; // 값 저장
    }

    //kosis api호출할 거임 성공하면 List<kosisStatisticResponseDto> 저장하고 아니면 예외처리할거임
    // 예외 처리 3가지 인 이유: RestClient는 에러 상태도 통과시키기 때문에 잡아야하고, 서버 자체에 연결이 안된 경우, 앞 두 케이스에서 던지 예외가 마지막 exception e에 안잡히게 하기 위해
    public List<KosisStatisticResponseDto> getRegularSportsParticipation() {
        try {
            KosisStatisticResponseDto[] response = restClient.get() // restClient get 메소드 사용
                    .uri(kosisApiUrl)// yml 파일 설정한 url로 들어가겠다.
                    .retrieve() // 실제로 요청을 한다
                    .onStatus(HttpStatusCode::isError, (request, res) -> { //요청을 했고 응답이 400 or 500번대 에러라면
                        log.error("KOSIS API error: {}", res.getStatusCode()); // 로그 출력해라
                        throw new BusinessException( //그리고 예외 처리해라
                                ErrorCode.KOSIS_API_REQUEST_FAILED,
                                ErrorCode.KOSIS_API_REQUEST_FAILED.getMessage()
                        );
                    })
                    .body(KosisStatisticResponseDto[].class); //json 바디 부분을 kosisStatisticResponseDTO형의 배열로 변환한다

            if (response == null || response.length == 0) { // 데이터가 없는 경우, 데이터가 없다는 로직을 던진다.
                log.warn("응답이 비어있습니다.");
                throw new BusinessException(
                        ErrorCode.KOSIS_DATA_NOT_FOUND,
                        ErrorCode.KOSIS_DATA_NOT_FOUND.getMessage()
                );
            }

            return Arrays.asList(response); // 문제 없으니 return 한다

        } catch (ResourceAccessException e) { //서버 자체에 접근이 불가한 경우를 잡는다.
            log.error("서버 연결 실패: {}", e.getMessage());
            throw new BusinessException(
                    ErrorCode.KOSIS_API_REQUEST_FAILED,
                    ErrorCode.KOSIS_API_REQUEST_FAILED.getMessage()
            );
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("예기치 않은 오류: {}", e.getMessage());
            throw new BusinessException(
                    ErrorCode.KOSIS_API_REQUEST_FAILED,
                    ErrorCode.KOSIS_API_REQUEST_FAILED.getMessage()
            );
        }
    }
}
