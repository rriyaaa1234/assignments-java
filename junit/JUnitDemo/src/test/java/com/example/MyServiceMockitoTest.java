import org.junit.Test;
import org.mockito.Mockito;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;
public class MyServiceMockitoTest {

  @Test
  public void testExternalApi(){
    //creates fake api instead of real api
ExternalApi mockApi =
    Mockito.mock(ExternalApi.class);
    //If somebody calls:getdata() retur  fake data

    when(mockApi.getData()).thenReturn("Mock Data");
//Inject fake API.
    MyService service =new MyService(mockApi);
    String result=service.fetchData();
    assertEquals("Mock Data",result);
  }
  
}
