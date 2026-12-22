import React from "react";

export function Preview(props: { html: string }) {
  return <div dangerouslySetInnerHTML={{ __html: props.html }} />;
}
