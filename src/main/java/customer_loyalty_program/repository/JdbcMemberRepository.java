package customer_loyalty_program.repository;

import customer_loyalty_program.model.Member;
import customer_loyalty_program.database.DbConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * JDBC implementation of the MemberRepository interface.
 * Every method in this class interacts with the database to perform CRUD operations on members.
 */
public class JdbcMemberRepository implements MemberRepository {

    private static final String INSERT_SQL = "INSERT INTO members (first_name, last_name, email, phone_number, points_balance)" + " VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM members WHERE id = ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM members";
    private static final String UPDATE_SQL = "UPDATE members SET first_name = ?, last_name = ?, email = ?, phone_number = ?, points_balance = ? WHERE id = ?";
    private static final String DELETE_SQL = "DELETE FROM members WHERE id = ?";

    /**
     * Insert a new member and set the generated id on the object.
     *
     * @param member the member to save (its id is ignored)
     * @return the same member object with the database id.
     */
    @Override
    public Member create(Member member) {
        try (Connection connection = DbConnector.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, member.getFirstName());
            statement.setString(2, member.getLastName());
            statement.setString(3, member.getEmail());
            statement.setString(4, member.getPhoneNumber());
            statement.setInt(5, member.getPointsBalance());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    member.setId(keys.getLong(1));
                }
            }
            return member;
        } catch (SQLException e) {
            throw new RepositoryException("Could not create member", e);
        }
    }

    /**
     * Finds one member by id.
     *
     * @param id the id of the member to find
     * @return the member with the given id or an empty Optional if not found
     */

    @Override
    public Optional<Member> findById(Long id) {
        try (Connection connection = DbConnector.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID_SQL)) {

            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RepositoryException("Could not find member " + id, e);
        }
    }

    /**
     * Loads every member from the database
     *
     * @return a list of all members, empty if none found
     */

    @Override
    public List <Member> findAll(){
        List<Member> members = new ArrayList<>();
        try (Connection connection = DbConnector.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                members.add(mapRow(resultSet));
            }
            return members;
        } catch (SQLException e) {
            throw new RepositoryException("Could not find members", e);
        }
    }
    /**
     * Updates an existing member, matched by id.
     *
     * @param member the member with its new values
     * @return true if the member was updated, false otherwise
     * @throws IllegalArgumentException if the member is null
     */

    @Override
    public boolean update(Member member){
        if (member == null || member.getId() == null) {
            throw new IllegalArgumentException("Member and member id cannot be null");
        }
        try (Connection connection = DbConnector.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SQL)) {

            statement.setString(1, member.getFirstName());
            statement.setString(2, member.getLastName());
            statement.setString(3, member.getEmail());
            statement.setString(4, member.getPhoneNumber());
            statement.setInt(5, member.getPointsBalance());
            statement.setLong(6, member.getId());
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RepositoryException("Could not update member " + member.getId(), e);
        }
    }

    /**
     * Deletes a member, matched by id.
     *
     * @param id the id of the member to delete
     * @return true if the member was deleted, false otherwise
     */

    @Override
    public boolean deleteById(Long id){
        try (Connection connection = DbConnector.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {

            statement.setLong(1, id);
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RepositoryException("Could not delete member " + id, e);
        }
    }

    /**
     * Converts the current row of a ResultSet into a Member object.
     * Shared by findById and findAll
     */

    private Member mapRow(ResultSet resultSet) throws SQLException {
        return new Member(
                resultSet.getLong("id"),
                resultSet.getString("first_name"),
                resultSet.getString("last_name"),
                resultSet.getString("email"),
                resultSet.getString("phone_number"),
                resultSet.getInt("points_balance"));
    }
}
