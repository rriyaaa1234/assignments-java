import org.junit.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.verify;

public class MyServiceVerifyTest {
  @Test
  public void testVerifyInteraction(){
    ExternalApi mockApi=Mockito.mock(ExternalApi.class);
    MyService service=new MyService(mockApi);
    service.fetchData();
    //Check whether
//tData()
//was called
    verify(mockApi).getData();
  }
  
}
