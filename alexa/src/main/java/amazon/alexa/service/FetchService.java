package amazon.alexa.service;

import java.io.IOException;
import java.sql.SQLException;

public interface FetchService {
	void fetchEmployee()throws SQLException, IOException;
}
