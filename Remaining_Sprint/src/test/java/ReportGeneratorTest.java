import org.example.dao.classes.ReportGenerator;
import org.example.entity.Order;
import org.example.entity.Rider;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReportGeneratorTest {

    @Test
    void testGetIdleRidersWithEmptyList() {

        List<Rider> riders = new ArrayList<>();

        List<Rider> result = ReportGenerator.getIdleRiders(riders);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

}