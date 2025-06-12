import Pagination from "react-bootstrap/Pagination";

const Paginacija = ({ currentPage, totalPages, onPageChange }) => {
  const pageItems = [];

  const startPage = Math.max(1, currentPage - 2);
  const endPage = Math.min(totalPages, currentPage + 2);

  if (currentPage > 1) {
    pageItems.push(
      <Pagination.Prev
        key="prev"
        onClick={() => onPageChange(currentPage - 1)}
      />
    );
  } else {
    pageItems.push(<Pagination.Prev key="prev" disabled />);
  }

  for (let page = startPage; page <= endPage; page++) {
    pageItems.push(
      <Pagination.Item
        key={page}
        active={page === currentPage}
        onClick={() => onPageChange(page)}
      >
        {page}
      </Pagination.Item>
    );
  }

  if (currentPage < totalPages) {
    pageItems.push(
      <Pagination.Next
        key="next"
        onClick={() => onPageChange(currentPage + 1)}
      />
    );
  } else {
    pageItems.push(<Pagination.Next key="next" disabled />);
  }

  return <Pagination>{pageItems}</Pagination>;
};

export default Paginacija;
